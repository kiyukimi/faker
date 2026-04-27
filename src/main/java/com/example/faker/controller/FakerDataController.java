package com.example.faker.controller;

import com.example.faker.service.FakerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/faker")
public class FakerDataController {

    @Autowired
    private FakerService fakerService;

    // 用户数据接口
    @GetMapping("/user")
    public String getUserData() {
        return fakerService.generateUser();
    }

    // 公司数据接口
    @GetMapping("/company")
    public String getCompanyData() {
        return fakerService.generateCompany();
    }
}