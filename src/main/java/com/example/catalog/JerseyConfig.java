package com.example.catalog;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.stereotype.Component;
import jakarta.ws.rs.ApplicationPath;
@Component @ApplicationPath("/jersey") public class JerseyConfig extends ResourceConfig {
 public JerseyConfig(){register(JerseyCatalog.class);}
}

