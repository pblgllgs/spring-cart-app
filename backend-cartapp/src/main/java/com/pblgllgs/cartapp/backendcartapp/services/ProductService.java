package com.pblgllgs.cartapp.backendcartapp.services;

import com.pblgllgs.cartapp.backendcartapp.models.entities.Product;

import java.util.List;

public interface ProductService {

    List<Product> findAll();
}
