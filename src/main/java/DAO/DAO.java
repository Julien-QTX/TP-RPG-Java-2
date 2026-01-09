package main.java.DAO;

import java.util.List;

public interface DAO<T> {

    void save(T item);

    T findByName(String name);

    List<T> findAll();

    boolean delete(String name);

    int count();
}
