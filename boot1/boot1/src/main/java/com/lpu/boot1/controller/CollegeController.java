package com.lpu.boot1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.lpu.boot1.entity.College;
import com.lpu.boot1.Service.CollegeService;

@RestController
public class CollegeController {

    @Autowired
    private CollegeService cs;

    @PostMapping("/college")
    public College saveCollege(@RequestBody College c) {

        if(c.getStudents()!=null){
            c.getStudents().forEach(s -> s.setCollege(c));
        }

        return cs.saveCollege(c);
    }
    
    @GetMapping("/college/{id}")
    public College getCollege(@PathVariable int id) {
        return cs.findById(id);
    }

    @GetMapping("/college")
    public List<College> getAll(){
        return cs.findAll();
    }

    @DeleteMapping("/college/{id}")
    public String delete(@PathVariable int id){
        cs.deleteById(id);
        return "College Deleted";
    }
}