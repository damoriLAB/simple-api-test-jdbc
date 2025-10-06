package com.zzorg.apps.domain.repository;

import java.util.List;
import java.util.Optional;

public interface Repository <T> {


    public T save(T entity);

    public Optional<T> findById(Long id);

    public Optional<T> update(T entity);

    public void deleteById(long id);

    public List<T> findAll();
}
