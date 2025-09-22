package org.example.service;

import org.example.model.Demo;
import org.example.repository.DemoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class DemoService {

    @Autowired
    private DemoRepository demoRepository;

    //@Transactional
    public Demo saveDemo(Demo demo) {

        return demoRepository.save(demo);
    }

    public  Optional<Demo> getDemo(int id) {

        return demoRepository.findById(id);
        }

    public String deleteDemo(int id) {
        demoRepository.deleteById(id);
        return "Deleted Successfully";
    }

    public void mergeDemo(int id, String name, long number) {
        Optional<Demo> optionalDemo = demoRepository.findById(id);
        if (optionalDemo.isPresent()) {
            Demo demo = optionalDemo.get();
            demo.setName(name);
            demo.setNumber(number);
            demoRepository.save(demo);
        } else {
            throw new RuntimeException("Demo not found with id: " + id);
        }

    }

    public List<Demo> getAllDemos() {
        return demoRepository.findAll();
    }
}
