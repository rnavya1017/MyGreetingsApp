package com.bridgelabz.service;

import com.bridgelabz.model.Greeting;
import com.bridgelabz.repository.GreetingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GreetingService {
    @Autowired
    private GreetingRepository greetingRepository;
    public int createGreeting(Greeting greeting)
    {
        return greetingRepository.createGreeting(greeting);
    }

    public Greeting getGreetingById(int id)
    {
        return greetingRepository.getGreetingById(id);
    }

    public List<Greeting> getAllGreetings()
    {
        return greetingRepository.getAllGreetings();
    }
    public int updateGreeting(int id,Greeting greeting)
    {
        return greetingRepository.updateGreeting(id,greeting);
    }
    public int deleteGreeting(int id)
    {
        return greetingRepository.deleteGreeting(id);
    }

    public List<Greeting> searchGreetings(String name)
    {
        return greetingRepository.searchGreetings(name);
    }
    public List<Greeting> getUserGreetings(String name)
    {
        return greetingRepository.getUserGreetings(name);
    }
}
