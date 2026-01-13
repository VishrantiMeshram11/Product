package com.example.product.repository;

import com.example.product.model.Product;
import exception.ProductNotFound;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;


@Repository
public class ProductRepository {
    private  final ArrayList<Product> list = new ArrayList<>();

    public List<Product> findAll(){
        return list;
    }

    public Product findById(int id){
        return list.stream().filter(p ->p.getProductid() == id).findFirst()
                .orElse(null);
    }

    public void save(Product product){
        list.add(product);
    }

    public void deleteById( int id){
//       list = list.stream().filter(p ->p.getProductid() != id)
//
        /// Error -> Cannot used lamba index
//        list.stream().map(p ,index) ->{
//            p.getProductId() == id ? list.remove(index) : null
//        });

//        /// Method 1
//        for(int i = 0; i < list.size(); i++){
//            if(list.get(i).getProductid() == id){
//                list.remove(i);
//                break;
//            }
            ///Method 2 is Collection -> removeif()
        list.removeIf(p -> p.getProductid() == id);
        }


        public boolean updateById( int id,Product product){
         Product existingProduct = findById(id);
         if(existingProduct != null){
             existingProduct.setName(product.getName());
             existingProduct.setType(product.getType());
             existingProduct.setCost(product.getCost());
             return true;
         }
             throw  new ProductNotFound("Product Not Found");
         }
    public List<Product> searchByName(String name) {
        return list.stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }
}

///  Different Annotations are used in this
