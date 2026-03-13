package com.example.productcrud;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.productcrud.entity.Product;
import com.example.productcrud.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    ProductService service;

    @PostMapping("/add")
    public Product add(@RequestBody Product p){
        return service.add(p);
    }

    @GetMapping("/all")
    public List<Product> getAll(){
        return service.getAll();
    }

    @PutMapping("/update")
    public Product update(@RequestBody Product p){
        return service.update(p);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        service.delete(id);
        return "Deleted";
    }
}