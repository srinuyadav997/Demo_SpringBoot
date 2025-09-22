package org.example.controller;

import org.example.model.Demo;
import org.example.service.DemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/demo")
public class DemoController {
    @Autowired
    private DemoService demoService;

    @GetMapping("/saveDemo")
    public Optional<Demo> saveDemo(@RequestParam int id){
        return demoService.getDemo(id);
    }
    @DeleteMapping("/deleteDemo")
    public String deleteDemo(@RequestParam int id){
        return demoService.deleteDemo(id);
    }
    @PutMapping("/updateDemo")
    public String updateDemo(@RequestParam int id, @RequestParam String name, @RequestParam long number){
        demoService.mergeDemo(id, name, number);
        return "Updated Successfully";
    }
    @GetMapping("/getAllDemos")
    public String getAllDemos(){
        return demoService.getAllDemos().toString();
    }
}
