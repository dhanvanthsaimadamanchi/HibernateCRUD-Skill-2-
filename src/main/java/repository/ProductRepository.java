package com.example.productcrud.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.productcrud.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    // ⭐ Sorting using HQL

    @Query("from Product p order by p.price asc")
    List<Product> sortByPriceAsc();

    @Query("from Product p order by p.price desc")
    List<Product> sortByPriceDesc();

    @Query("from Product p order by p.quantity desc")
    List<Product> sortByQuantityDesc();


    // ⭐ Aggregate Functions

    @Query("select count(p) from Product p")
    long totalProducts();

    @Query("select count(p) from Product p where p.quantity > 0")
    long countAvailableProducts();

    @Query("select min(p.price) from Product p")
    double minPrice();

    @Query("select max(p.price) from Product p")
    double maxPrice();


    // ⭐ GROUP BY

    @Query("select p.description, count(p) from Product p group by p.description")
    List<Object[]> groupByDescription();


    // ⭐ WHERE (Price Range)

    @Query("from Product p where p.price between ?1 and ?2")
    List<Product> findProductsInPriceRange(double min, double max);


    // ⭐ LIKE Queries

    @Query("from Product p where p.name like ?1")
    List<Product> findByNameLike(String pattern);


    // ⭐ Pagination (Spring provides automatically)

    Page<Product> findAll(Pageable pageable);

}