package com.example.product.controllers;

import com.example.product.models.Product;
import com.example.product.services.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private ProductService productService;

    public ProductController(ProductService productService){
        this.productService= productService;
    }

    @GetMapping("{id}")
    public Product getProductById(@PathVariable("id") Long id){
        return productService.getProductById(id);
    }


    @GetMapping()
    public List<Product> getAllProducts(){
        return new ArrayList<>();
    }


    @PostMapping()
    public Product createProduct(@RequestBody Product product){
        return null;
    }


    @PatchMapping("/{id}")
    public Product updateProduct(@PathVariable("id") Long productid,@RequestBody Product product){
        return null;
    }

    @PutMapping("/{id}")
    public Product replaceProduct(@PathVariable("id") Long productid,@RequestBody Product product){
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteMapping(@PathVariable("id") Long id){

    }



}
