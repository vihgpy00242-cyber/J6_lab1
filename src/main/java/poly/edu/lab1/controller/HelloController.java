package poly.edu.lab1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {

    // Chú thích (Annotation) map với url là /poly/hello
    @GetMapping("/poly/hello")
    public String hello() {
        // Trả về tên file hello.html (không cần ghi đuôi .html)
        return "hello";
    }
}