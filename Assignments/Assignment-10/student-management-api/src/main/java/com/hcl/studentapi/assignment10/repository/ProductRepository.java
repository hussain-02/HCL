package com.hcl.studentapi.assignment10.repository;

import java.util.Optional;

public interface ProductRepository {

    void save(Product product);

    Optional<Product> findById(Long id);
}
