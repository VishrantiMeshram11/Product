package com.example.product.controller;

import com.example.product.model.Product;
import com.example.product.service.ProductService;
import exception.ProductNotFound;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService Service){
        this.service = Service;
    }

    @GetMapping
//    @RequestMapping(method = RequestMethod.GET)
    public List<Product> getAll(){
        return service.getAllProducts(); ///Get List as Response
    }

    @PostMapping
//    @RequestMapping(method = RequestMethod.POST)
    public String createProduct(@RequestBody Product product){
        if(service.createProduct(product)){
            return "Add Successfully";
        }
        return "Failed to Add";
    }

    @GetMapping("/{id}")
    public  Product getById(@PathVariable int id){
        return  service.findById(id);
    }

    @DeleteMapping("/{id}")
    public String deletedByID(@PathVariable int id){
        try {
            service.deleteByID(id);
            return "Deleted Successfully";
        } catch (Exception e) {
            return "Fail to Delete";
        }
    }


    @PutMapping("/{id}")
    public String updateById( @PathVariable int id , @RequestBody Product product){
        try {
            service.updateProduct(id,product);
            return "Update Successfully";
            }catch (ProductNotFound e){
            return  "Fail to Update -> Product not Found";
        }
    }

    ///  another way to write
//    @PutMapping("/{id}")
//    public String updateById(
//            @PathVariable int id,
//            @RequestBody Product product) {
//
//        return service.updateProduct(id, product)
//                ? "Updated Successfully"
//                : "Product Not Found";
//    }

//    @GetMapping("/search")
//    public List<Product> search(){
//         return service.getAllProducts();
//    }

    @GetMapping("/search/{name}")
    public  List<Product> searchByName (@PathVariable String name){
        try{
            return service.searchByName((name));
        }catch (Exception e){
            return  new ArrayList<>();
        }
    }
}


