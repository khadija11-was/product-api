package oi.hamadeni.productapi.dao;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface IDao<K, T>{
    void Add(T obj);
    Optional<T> get(K code);
    void Update(K code, T obj);
    void Delete(K code);
    List<T> All();
    void patch(K key, Map<String, Object> champs);
}
