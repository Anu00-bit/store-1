package com.store.application.repositories;

import com.store.application.dtos.ProductSummaryDTOS;
import com.store.application.entities.Category;
import com.store.application.entities.Product;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends CrudRepository<Product, Long> {

    List<Product> findByName(String name);

    @Query("select p from Product p join p.category where p.price between :min and :max order by p.name")
    List<Product> findProducts(
            @Param("min") BigDecimal min,
            @Param("max") BigDecimal max
    );



    @Query("select count(*) from Product p where p.price between :min and :max")
    long countProducts(
            @Param("min") BigDecimal min,
            @Param("max") BigDecimal max
    );

    @Modifying
    @Query("update Product p set p.price = :newPrice where p.category.id = :categoryId")
    void updatePriceByCategory( @Param("newPrice") BigDecimal newPrice,
                                @Param("categoryId") Byte categoryId);


    @Query("select p from Product p where p.category = ?1")
    List<ProductSummaryDTOS> findByCategory(Category category);
}
