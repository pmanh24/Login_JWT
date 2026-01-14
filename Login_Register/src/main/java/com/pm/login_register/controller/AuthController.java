package com.pm.login_register.controller;


import com.pm.login_register.Service.RegisterService;
import com.pm.login_register.dto.LoginRequest;
import com.pm.login_register.dto.ProfileRequest;
import com.pm.login_register.entity.UserProfile;
import com.pm.login_register.jwt.JwtService;
import com.pm.login_register.security.CustomUserDetail;
import com.pm.login_register.security.CustomUserDetailService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    //thằng này cầm username/pass đi so sánh trong db
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final CustomUserDetailService customUserDetailService;
    private final RegisterService registerService;

    public AuthController(AuthenticationManager authenticationManager,
                          JwtService jwtService,
                          CustomUserDetailService customUserDetailService, RegisterService registerService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.customUserDetailService = customUserDetailService;
        this.registerService = registerService;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        //kieemr tra cho tao xem dung data chua
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        //lay thong tin user cho tao
        CustomUserDetail user = (CustomUserDetail) customUserDetailService.loadUserByUsername(request.getUsername());
        return jwtService.generateToken(user);
    }

//    @GetMapping("/user/{id}/profile")
//    @PreAuthorize("hasRole('USER') and #id == principal.id")
//    public UserProfile getProfile(@PathVariable Long id) {
//        return registerService.getProfile(id);
//    }

    @GetMapping("/user/profile")
    @PreAuthorize("hasRole('USER')")
    public UserProfile getProfile(Authentication auth){
        CustomUserDetail userDetail = (CustomUserDetail) auth.getPrincipal();
        System.out.println(userDetail);
        return registerService.getProfile(userDetail.getId());
    }

    @GetMapping("/hellome")
    @PreAuthorize("hasRole('USER')")
    public Object hello() {
        return SecurityContextHolder.getContext().getAuthentication();
    }


    @PutMapping("/user/profile/update")
    @PreAuthorize("hasRole('USER')")
    public UserProfile updateProfile(Authentication auth,@RequestBody ProfileRequest request){

        CustomUserDetail userDetail = (CustomUserDetail) auth.getPrincipal();
        Long id = userDetail.getId();

        return registerService.updateProfile(id,request);

    }

}
