package com.zzorg.apps.domain.repository.DAO;

import com.zzorg.apps.domain.annotation.PrimaryKey;
import com.zzorg.apps.infrastructure.exception.DatabaseException;
import com.zzorg.apps.infrastructure.mapper.EntityMapper;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.Date;
import java.util.stream.Collectors;

@AllArgsConstructor
public abstract class GeneralDAO<T> {
    protected final Connection conn;
    protected final String table;
    protected final Class<T> clazz;
    protected  Field idField;

    private static final Logger logger = LoggerFactory.getLogger(GeneralDAO.class);


    protected Field getIdField() {
        if(idField != null) return idField;
        idField = Arrays.stream(clazz.getDeclaredFields())
                .filter(f -> f.isAnnotationPresent(PrimaryKey.class))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Primary Key not found in:" + clazz.getName()));
        idField.setAccessible(true);
        return idField;
    }

    private Map<String, Object> objectToMap(T obj){
        Map<String, Object> map = new HashMap<>();

        for(Field field : obj.getClass().getDeclaredFields()) {
            field.setAccessible(true);

            try {
                Object value = field.get(obj);
                // TODO : Implement @ignore field
                if(!field.equals(getIdField()) && value != null) map.put(field.getName(), value);
            } catch (IllegalAccessException e) {
                logger.error("Field is not accessible {}",field);
                throw new RuntimeException(e);
            }
        }

        return map;
    }


    protected Long insert(T obj) {
        Map<String, Object> data = objectToMap(obj);

        Timestamp now = Timestamp.valueOf(LocalDateTime.now());

        List<String> columns = new ArrayList<>(data.keySet());

        String placeholders = columns.stream().map(ctx -> "?").collect(Collectors.joining(", "));

        String sql = String.format("INSERT INTO %s (%s) VALUES (%s)", table, String.join(", ", columns), placeholders);

        try(PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)){
            int i = 1;
            for(String col : columns){
                Object value = data.get(col);
                if (value instanceof LocalDateTime) {
                    ps.setTimestamp(i++, Timestamp.valueOf((LocalDateTime) value));
                } else if (value instanceof LocalDate) {
                    ps.setDate(i++, java.sql.Date.valueOf((LocalDate) value));
                } else if (value instanceof Date) {
                    ps.setTimestamp(i++, new Timestamp(((Date) value).getTime()));
                } else {
                    ps.setObject(i++, value);
                }
            }
            ps.executeUpdate();

            try(ResultSet rs = ps.getGeneratedKeys()){
                if (rs.next()) {
                    Long id = rs.getLong(1);
                    try {
                        idField.set(obj,id);
                        logger.info("new {} in {} with id {}", clazz.getSimpleName(),table, id);

                    } catch (IllegalAccessException e) {
                        logger.error("ID Field is not accessible {}",getIdField());
                        throw new RuntimeException(e);
                    }
                    return id;
                }
            }
        } catch (SQLException e) {
            logger.error("SQL error in insert");
            throw new DatabaseException(e);

        }

    return null;
    }

    protected T findById(Object id) {
        String sql = String.format("SELECT * FROM %s WHERE %s = ?", table, getIdField().getName());
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setObject(1,id);

            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    return EntityMapper.mapResultSetToEntity(rs,clazz);
                }

            }

        } catch (SQLException e) {
            logger.error("SQL error in findById");
            throw new DatabaseException(e);
        }
        return null;

    }

    protected int updateById(Object id, T obj ){
        Map<String, Object> data = objectToMap(obj);
        if(data.isEmpty()) throw new IllegalArgumentException("Invalid Object");

        String setClause = data.keySet().stream().map(col -> col + " = ?").collect(Collectors.joining(", "));
        String sql = String.format("UPDATE %s SET %s WHERE %s = ?", table, setClause,idField.getName());

        try(PreparedStatement ps = conn.prepareStatement(sql)){
            int i = 1;
            for (String col : data.keySet()){
                Object value = data.get(col);
                //logger.info(" col {} , i {}, sql {} ", col, i, sql);
                if (value instanceof LocalDateTime) {
                    ps.setTimestamp(i++, Timestamp.valueOf((LocalDateTime) value));
                } else if (value instanceof LocalDate) {
                    ps.setDate(i++, java.sql.Date.valueOf((LocalDate) value));
                } else if (value instanceof Date) {
                    ps.setTimestamp(i++, new Timestamp(((Date) value).getTime()));
                } else {
                    ps.setObject(i++, value);
                }

            }
            ps.setObject(i, id);
            int result = ps.executeUpdate();

            if(result == 1) logger.info("{} updated by ID : {}",clazz.getSimpleName(), id);
            return result;

        } catch (SQLException  e) {
            throw new RuntimeException(e);
        }

    }

    protected int deleteById(Object id) {
        String sql = String.format("DELETE FROM %s WHERE %s = ?", table, getIdField().getName());
        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setObject(1, id);
            int result = ps.executeUpdate();
            if(result == 1) logger.info("{} deleted by ID : {}",clazz.getSimpleName(), id);

            return  result;

        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
    }

    protected List<T> findAll(){
        String sql = String.format("SELECT * FROM %s ", table);
        List<T> list = new LinkedList<>();

        try (
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ){
            while (rs.next()){
                T entity = EntityMapper.mapResultSetToEntity(rs, clazz);
                list.add(entity);
            }

            return list;

        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
    }
}
