ALTER TABLE wishlist

    DROP foreign Key fk_wishlist_on_product ;

ALTER TABLE wishlist

         add constraint fk_wishlist_on_product
foreign key (product_id) references products(id)
on delete cascade;