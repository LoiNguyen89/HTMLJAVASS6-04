package controller;

import entity.User;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class RegistrationController {


    @GetMapping("") // @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("user", new User());
        return "registration";
    }

    @PostMapping("/register")
    public String processForm(@ModelAttribute("user") User user, Model model) {
        boolean hasError = false;

        if (user.getUserName() == null || user.getUserName().trim().isEmpty()) {
            model.addAttribute("nameError", "Tên không được để trống");
            hasError = true;
        }

        if (user.getEmail() == null || !user.getEmail().matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            model.addAttribute("emailError", "Email không hợp lệ");
            hasError = true;
        }

        if (user.getPhoneNumber() == null || !user.getPhoneNumber().matches("^(0[3|5|7|8|9])+([0-9]{8})$")) {
            model.addAttribute("phoneError", "Số điện thoại Việt Nam không hợp lệ");
            hasError = true;
        }

        if (hasError) {
            return "registration";
        }

        model.addAttribute("user", user);
        return "result";
    }
}
