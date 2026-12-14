package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/web")
    public String showPage() {
        return "index"; // Trả về đúng tên file index.html trong thư mục templates
    }
}