package com.example.catalog;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.springframework.stereotype.Component;
@Component @Path("/") @Produces(MediaType.APPLICATION_JSON) @Consumes(MediaType.APPLICATION_JSON)
public class JerseyCatalog {
 private final CatalogService s;
 public JerseyCatalog(CatalogService s){this.s=s;}
 @GET @Path("categories") public Object categories(@QueryParam("page") @DefaultValue("0") int p,@QueryParam("size") @DefaultValue("20") int n){return s.categories(p,n);}
 @GET @Path("categories/{id}") public Category category(@PathParam("id") long id){return s.category(id);}
 @POST @Path("categories") public Category create(Category c){c.id=null;return s.save(c);}
 @PUT @Path("categories/{id}") public Category update(@PathParam("id") long id,Category c){s.category(id);c.id=id;return s.save(c);}
 @DELETE @Path("categories/{id}") public void delete(@PathParam("id") long id){s.deleteCategory(id);}
 @GET @Path("items") public Object items(@QueryParam("page") @DefaultValue("0") int p,@QueryParam("size") @DefaultValue("20") int n,@QueryParam("categoryId") Long id){return s.items(p,n,id);}
 @GET @Path("items/{id}") public Item item(@PathParam("id") long id){return s.item(id);}
 @POST @Path("items") public Item createItem(Item i){i.id=null;return s.save(i);}
 @PUT @Path("items/{id}") public Item updateItem(@PathParam("id") long id,Item i){s.item(id);i.id=id;return s.save(i);}
 @DELETE @Path("items/{id}") public void deleteItem(@PathParam("id") long id){s.deleteItem(id);}
 @GET @Path("categories/{id}/items") public Object related(@PathParam("id") long id,@QueryParam("page") @DefaultValue("0") int p,@QueryParam("size") @DefaultValue("20") int n){return s.items(p,n,id);}
}

