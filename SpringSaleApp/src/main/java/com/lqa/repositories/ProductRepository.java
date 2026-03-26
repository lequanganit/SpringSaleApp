/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lqa.repositories;

import com.lqa.pojo.Product;
import java.util.List;
import java.util.Map;

/**
 *
 * @author QUANG AN
 */
public interface ProductRepository {
    List<Product> getProducts(Map<String, String> params);
    void addOrUpdateProduct(Product p);
}
