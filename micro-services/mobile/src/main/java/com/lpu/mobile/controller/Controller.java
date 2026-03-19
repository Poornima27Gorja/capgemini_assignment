package com.lpu.mobile.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.lpu.mobile.controller.Mobile;
import com.lpu.mobile.controller.repository;

@RestController
@RequestMapping("/mobile")
public class Controller {

    @Autowired
    private repository repo;

    @PostMapping
    public Mobile save(@RequestBody Mobile mobile) {
        return repo.save(mobile);
    }

    @GetMapping
    public List<Mobile> getAll() {
        return repo.findAll();
    }
}