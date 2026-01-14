package com.pm.login_register.controller;


import com.pm.login_register.Service.RegisterService;
import com.pm.login_register.dto.RegisterRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class RegisterController {

    @Value("${jwt.token}")
    private String token;
    private final RegisterService registerService;

    public RegisterController(RegisterService registerService){
        this.registerService = registerService;
    }

    @PostMapping("/register")
    public void register(@RequestBody RegisterRequest request){
        registerService.register(request);
    }

    @GetMapping("/hehe")
    public String test(){
        System.out.println(token);
        return "hehehe";
    }

}
