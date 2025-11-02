package com.pblgllgs.cartapp.backendcartapp.repositories;

import com.pblgllgs.cartapp.backendcartapp.models.entities.Product;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepository extends CrudRepository<Product, Long> {
}
