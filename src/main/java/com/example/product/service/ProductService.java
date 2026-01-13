package com.example.product.service;

import com.example.product.model.Product;
import com.example.product.repository.ProductRepository;
import exception.ProductNotFound;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public boolean createProduct(Product product) {
        try {
            repository.save(product);
        } catch (Exception e) {
            System.out.println(e);
            return false;
        }
        return true;
    }

    public Product findById(int id) {
        try {
            return repository.findById(id);
        } catch (Exception e) {
            throw e;
        }
    }

    public boolean deleteByID(int id) {
        try {
            repository.deleteById(id);
            return true;
        } catch (Exception e) {
            throw e;
        }
    }

    public boolean updateProduct(int id, Product product) {
        try {
            repository.updateById(id, product);
            return  true;
        } catch (ProductNotFound e) {
            throw e;
        }
    }

    public List<Product> searchByName(String name){
     try{
         return repository.searchByName(name);
     } catch (Exception e) {
         throw e;
     }
}

//        ArrayList<Product> list = new ArrayList<>();
//        Product p1 = new Product(1,"Electronic",2000);
//        Product p2 = new Product(1,"Electronic");
//        list.add(p1);
//        list.add(p2);
//        return list;

}
