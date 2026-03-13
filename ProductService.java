package com.example.productcrud.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.productcrud.entity.Product;
import com.example.productcrud.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    ProductRepository repo;

    public Product add(Product p){
        return repo.save(p);
    }

    public List<Product> getAll(){
        return repo.findAll();
    }

    public Product update(Product p){
        return repo.save(p);
    }

    public void delete(int id){
        repo.deleteById(id);
    }
}