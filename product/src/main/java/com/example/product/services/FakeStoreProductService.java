package com.example.product.services;

import com.example.product.dtos.FakeStoreProductsDto;
import com.example.product.models.Category;
import com.example.product.models.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class FakeStoreProductService implements ProductService{

    //this service implemaentation uses fake store to fetch products from fake store.

    private RestTemplate restTemplate;
   public  FakeStoreProductService(RestTemplate restTemplate){
       this.restTemplate=restTemplate;
   }

   private Product convertFakeStoreProductDtoToProduct(FakeStoreProductsDto fakeStoreProductsDto){
       Product product=new Product();
       product.setId(fakeStoreProductsDto.getId());
       product.setTitle(fakeStoreProductsDto.getTitle());
       product.setImageUrl(fakeStoreProductsDto.getImage());
       product.setDescription(fakeStoreProductsDto.getDescription());
       product.setPrice(fakeStoreProductsDto.getPrice());
       product.setCategory(new Category());
       product.getCategory().setName(fakeStoreProductsDto.getCategory());

       return convertFakeStoreProductDtoToProduct(fakeStoreProductsDto);
   }

    @Override
    public Product getProductById(Long productId){
        //make a api call to fake store and get the product with the given id.
        FakeStoreProductsDto fakeStoreProductsDto=restTemplate.getForObject(
                "https://fakestoreapi.com/products/" + productId, FakeStoreProductsDto.class);

        //convert fakestoredto objev=ct into a product object
    return null;
    }
}
