package poly.edu.lab1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Ánh xạ cả 2 đường dẫn "/" và "/home" về chung một phương thức
    @GetMapping({"/", "/home"})
    public String trangChu() {
        return "home";
    }
}