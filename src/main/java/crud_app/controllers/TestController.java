package crud_app.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController{

    @GetMapping("/api/test/{resourceId}")
     public String getString(@PathVariable String resourceId){
        return "Hello, " + resourceId;
     }

     @PostMapping("/api/setProfile")
     public String receiveData(@RequestBody Profile profile){
        return  "Hello, " + profile.getName();
     }
}
