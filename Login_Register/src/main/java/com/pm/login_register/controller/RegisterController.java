package com.pm.login_register.controller;


import com.pm.login_register.Service.RegisterService;
import com.pm.login_register.dto.RegisterRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class RegisterController {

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
        return "hehehe";
    }

}
