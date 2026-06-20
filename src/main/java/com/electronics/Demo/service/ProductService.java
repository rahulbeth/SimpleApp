package com.electronics.Demo.service;

import com.electronics.Demo.model.Product;
import com.electronics.Demo.repository.ProductRepo;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Getter
@Service
public class ProductService {
    @Autowired
    ProductRepo repo;
//        List<Product> products = new ArrayList<>(Arrays.asList(new Product(101,"IPhone",50000),new Product(102,"OnePlus",37000),new Product(103,"Tablet",5000)));

    public List<Product> getProducts(){
        return repo.findAll();
    }

    public Product getProductById(int prodId) {
        return repo.findById(prodId).get();
    }

    public void addProduct(Product prod) {
        repo.save(prod);
    }

    public void updateProduct(Product prod) {
        repo.save(prod);
    }

    public void deleteProduct(int prodId) {
        repo.deleteById(prodId);
    }
}
