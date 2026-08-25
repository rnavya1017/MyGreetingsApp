package com.bridgelabz.controller;

import com.bridgelabz.model.Greeting;
import com.bridgelabz.service.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@RequestMapping("/greeting")
public class GreetingController {
    @Autowired
    private GreetingService greetingService;

    @PostMapping("/create")
    public int createGreeting(@RequestBody Greeting greeting)
    {
        return greetingService.createGreeting(greeting);
    }

    @GetMapping("/get/{id}")
    public Greeting getGreetingById(@PathVariable("id") int id)
    {
         return greetingService.getGreetingById(id);
    }

    @GetMapping("/all")
    public List<Greeting> getAllGreetings()
    {
        return greetingService.getAllGreetings();
    }

    @DeleteMapping("/delete/{id}")
    public int deleteGreeting(@PathVariable("id") int id)
    {
        return greetingService.deleteGreeting(id);
    }

    @GetMapping("/search")
    public List<Greeting> searchGreetings(@RequestParam("name") String name)
    {
        return greetingService.searchGreetings(name);
    }

    @GetMapping("/user/{name}")
    public List<Greeting> getUserGreetings(@PathVariable("name") String name)
    {
        return greetingService.getUserGreetings(name);
    }


}
