/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lqa.services;

import com.lqa.pojo.Product;
import java.util.List;
import java.util.Map;

/**
 *
 * @author QUANG AN
 */
public interface ProductService {
    public List<Product> getProducts(Map<String, String> params);

    public void addOrUpdateProduct(Product p);
    
}
