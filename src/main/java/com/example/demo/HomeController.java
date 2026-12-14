package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return """
            <!DOCTYPE html>
            <html>
            <body>
                <button style="background-color: green; color: white; padding: 10px 20px;">Yes</button>
                <button style="background-color: red; color: white; padding: 10px 20px;">No</button>
                <button style="background-color: yellow; color: red; padding: 100px 200px;">Hello</button>
            </body>
            </html>
            """;
    }
}
