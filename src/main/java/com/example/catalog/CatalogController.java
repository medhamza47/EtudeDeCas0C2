package com.example.catalog;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
@RestController @RequestMapping("/mvc") public class CatalogController {
 private final CatalogService s;
 public CatalogController(CatalogService s){this.s=s;}
 @GetMapping("/categories") public Page<Category> categories(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size){return s.categories(page,size);}
 @GetMapping("/categories/{id}") public Category category(@PathVariable long id){return s.category(id);}
 @PostMapping("/categories") public Category create(@RequestBody Category c){c.id=null;return s.save(c);}
 @PutMapping("/categories/{id}") public Category update(@PathVariable long id,@RequestBody Category c){s.category(id);c.id=id;return s.save(c);}
 @DeleteMapping("/categories/{id}") public void delete(@PathVariable long id){s.deleteCategory(id);}
 @GetMapping("/items") public Page<Item> items(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size,@RequestParam(required=false) Long categoryId){return s.items(page,size,categoryId);}
 @GetMapping("/items/{id}") public Item item(@PathVariable long id){return s.item(id);}
 @PostMapping("/items") public Item create(@RequestBody Item i){i.id=null;return s.save(i);}
 @PutMapping("/items/{id}") public Item update(@PathVariable long id,@RequestBody Item i){s.item(id);i.id=id;return s.save(i);}
 @DeleteMapping("/items/{id}") public void deleteItem(@PathVariable long id){s.deleteItem(id);}
 @GetMapping("/categories/{id}/items") public Page<Item> related(@PathVariable long id,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size){return s.items(page,size,id);}
}

