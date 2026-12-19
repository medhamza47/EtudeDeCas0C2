package com.example.catalog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.*;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
@RepositoryRestResource(path="items") public interface ItemRepository extends JpaRepository<Item,Long> {
 Page<Item> findByCategoryId(Long categoryId,Pageable pageable);
}

