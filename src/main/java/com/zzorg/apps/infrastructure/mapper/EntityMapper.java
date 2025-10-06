package com.zzorg.apps.infrastructure.mapper;

import java.lang.reflect.Field;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;


public class EntityMapper {

    public static <T> T mapResultSetToEntity(ResultSet rs, Class<T> clazz){

        try {
            T instance = clazz.getDeclaredConstructor().newInstance();

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            for (int i = 1; i <= columnCount; i++){
                String columnName = metaData.getColumnLabel(i);
                Object value = rs.getObject(columnName);
                if(value == null) continue;

                try{
                    Field field = clazz.getDeclaredField(columnName);
                    field.setAccessible(true);

                    Class<?> fieldType = field.getType();
                    Object convertedValue = convertValue(value, fieldType);

                    field.set(instance, convertedValue);
                } catch (Exception e) {
                    // TODO : logger()
                    throw new RuntimeException(e);
                }
            }

            return instance;
        } catch (Exception e) {
            throw new RuntimeException("Not was possible convert entity: " + clazz.getSimpleName(), e);
        }
    }


    private static Object convertValue(Object value, Class<?> targetType){
        if(value == null) return null;

        // to Long
        if(targetType.equals(Long.class) || targetType.equals(long.class)){
            if (value instanceof Integer) return ((Integer) value).longValue();
            if (value instanceof Number) return ((Number) value).longValue();
        }

        // convert to Integer
        if (targetType.equals(Integer.class) || targetType.equals(int.class)) {
            if (value instanceof Long) return ((Long) value).intValue();
            if (value instanceof Number) return ((Number) value).intValue();
        }

        // to LocalDateTime
        if (targetType.equals(LocalDateTime.class)) {
            if (value instanceof Timestamp) return ((Timestamp) value).toLocalDateTime();
        }

        // to LocalDate
        if (targetType.equals(LocalDate.class)) {
            if (value instanceof Date) return ((Date) value).toLocalDate();
        }

        return value;

    }
}
