package com.lpu.boot1.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.boot1.entity.College;
import com.lpu.boot1.repository.CollegeRepository;

@Service
public class CollegeService {

    private CollegeRepository cr;

    @Autowired
    public CollegeService(CollegeRepository cr) {
        this.cr = cr;
    }

    public College saveCollege(College c) {
        return cr.save(c);
    }

    public College findById(int id) {
        return cr.findById(id).orElse(null);
    }

    public List<College> findAll(){
        return cr.findAll();
    }

    public void deleteById(int id) {
        cr.deleteById(id);
    }

	
}