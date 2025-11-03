package com.devcaleb.Demo_Securty.repositories;

import com.devcaleb.Demo_Securty.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
