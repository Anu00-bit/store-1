package com.store.application.services;
import com.store.application.entities.Address;
import com.store.application.entities.Category;
import com.store.application.entities.User;
import com.store.application.repositories.AddressRepository;
import com.store.application.repositories.CategoryRepository;
import com.store.application.repositories.ProductRepository;
import com.store.application.repositories.UserRepositories;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepositories userRepositories;
    private final EntityManager entityManager;
    private final AddressRepository addressRepository;
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Transactional
    public void showEntityStates() {
        var user = User.builder()
                .name("Anlp doh")
                .email("asjjsjhaj@hgaan")
                .password("12345")
                .build();

        var address = Address.builder()
                .street("123 ALL St")
                .city("ALL St")
                .build();

        user.addAddress(address);
        userRepositories.save(user);
        addressRepository.save(address);

    }

    @Transactional
    public void deleteRelated() {
        var user = userRepositories.findById(1L).orElseThrow();
        var address = user.getAddresses().getFirst();
        user.removeAddress(address);
        userRepositories.save(user);

    }

   @Transactional
  public void manageProducts() {
       productRepository.deleteById(1L);
   }


    public void updateProductPrices() {
       productRepository.updatePriceByCategory(BigDecimal.valueOf(10), (byte)1);
    }

    public void fetchProducts(){
       var products = productRepository.findByCategory(new Category((byte)1));
        products.forEach(System.out::println);
    }
}

