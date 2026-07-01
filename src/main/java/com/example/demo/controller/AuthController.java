package com.example.demo.controller;

import com.example.demo.model.request.auth.RegisterInput;
import com.example.demo.model.entity.UserEntity;
import com.example.demo.service.UserServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final UserServiceImpl userService;
    public AuthController(UserServiceImpl userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String loginPages() {
        return "auth/login";
    }

    @GetMapping("/register")
    public String registerPage(Model model){
        if (!model.containsAttribute("registerInput")) {
            model.addAttribute("registerInput", new RegisterInput());

    }
        return "auth/register";
    }

    @PostMapping("/store")
    public String register(
            @Validated @ModelAttribute("registerInput") RegisterInput registerInput,
            BindingResult br,
            RedirectAttributes ra
    ) {
        if (br.hasErrors()) {
            ra.addFlashAttribute("org.springframework.validation.BindingResult.registerInput", br);
            ra.addFlashAttribute("registerInput", registerInput);
            return "redirect:/auth/register";
        }

        UserEntity user = new UserEntity();
        user.setName(registerInput.getName());
        user.setEmail(registerInput.getEmail());
        user.setPassword(registerInput.getPassword());
        user.setRole("WRITER");
        user.setStatus("ACTIVE");
        try {
            userService.register(user);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
            ra.addFlashAttribute("RegisterError", e.getMessage());
            return "redirect:/auth/register";
        }
        ra.addFlashAttribute("successMessage","ユーザーの登録が完了しました。");
        return "redirect:/auth/login";
    }
}
