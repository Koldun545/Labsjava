package ru.dealercenter.repository;

import ru.dealercenter.domain.Identifiable;
import java.util.List;
import java.util.Optional;

public interface Repository<T extends Identifiable> {
    void add(T entity);
    Optional<T> findById(String id);
    boolean removeById(String id);
    List<T> findAll();
}
