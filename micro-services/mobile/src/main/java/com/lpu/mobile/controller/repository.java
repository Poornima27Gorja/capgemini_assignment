package com.lpu.mobile.controller;


import org.springframework.data.jpa.repository.JpaRepository;
import com.lpu.mobile.controller.Mobile;

public interface repository extends JpaRepository<Mobile, Integer> {
}