package poly.edu.lab1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class HinhChuNhatController {

    @Autowired
    HttpServletRequest request;

    @GetMapping("/hcn/form")
    public String hienThiForm() {
        return "hinhchunhat";
    }

    @PostMapping("/hcn/tinh")
    public String tinhToan(Model model) {
        // Lấy dữ liệu từ form và chuyển sang kiểu double
        double chieuDai = Double.parseDouble(request.getParameter("chieudai"));
        double chieuRong = Double.parseDouble(request.getParameter("chieurong"));

        double dienTich = chieuDai * chieuRong;
        double chuVi = (chieuDai + chieuRong) * 2;

        // Đẩy kết quả ra view
        model.addAttribute("dientich", dienTich);
        model.addAttribute("chuvi", chuVi);

        return "hinhchunhat";
    }
}