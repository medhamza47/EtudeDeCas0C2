package com.example.catalog;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
@Service public class CatalogService {
 private final CategoryRepository categories;
 private final ItemRepository items;
 public CatalogService(CategoryRepository categories,ItemRepository items){this.categories=categories;this.items=items;}
 public Page<Category> categories(int page,int size){return categories.findAll(PageRequest.of(page,size));}
 public Page<Item> items(int page,int size,Long categoryId){Pageable p=PageRequest.of(page,size);return categoryId==null?items.findAll(p):items.findByCategoryId(categoryId,p);}
 public Category category(long id){return categories.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 public Item item(long id){return items.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 public Category save(Category c){return categories.save(c);}
 public Item save(Item i){if(i.category!=null && i.category.id!=null)i.category=category(i.category.id);return items.save(i);}
 public void deleteCategory(long id){categories.delete(category(id));}
 public void deleteItem(long id){items.delete(item(id));}
}

