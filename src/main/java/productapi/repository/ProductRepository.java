package productapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import productapi.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    // Derived query methods
    List<Product> findByCategory(String category);

    List<Product> findByPriceBetween(double min, double max);

    // JPQL Queries

    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> sortByPrice();

    @Query("SELECT p FROM Product p WHERE p.price > ?1")
    List<Product> findExpensive(double price);

    @Query("SELECT p FROM Product p WHERE p.category = ?1")
    List<Product> findProductByCategory(String category);
}