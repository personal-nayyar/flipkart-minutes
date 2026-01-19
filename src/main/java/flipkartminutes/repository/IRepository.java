package flipkartminutes.repository;

import java.util.List;
import java.util.Optional;

// To make use of repository design pattern
/**
 * Repository pattern is a design pattern that acts as an abstraction layer between the business logic layer and the data access layer.
 * It encapsulates the data access logic and provides a uniform interface for data access.
 * The repository pattern is commonly used in data access layers to encapsulate the data access logic and provide a uniform interface for data access.
 */
public interface IRepository<T, ID> {
    T save(T entity);
    Optional<T> findById(ID id);
    List<T> findAll();
    void deleteById(ID id);
    boolean existsById(ID id);
}
