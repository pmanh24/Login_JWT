package com.pm.login_register.jwt;

import com.pm.login_register.security.CustomUserDetail;
import com.pm.login_register.security.CustomUserDetailService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter { //Once per req la hàm cho req đi qua những cái nó từng đi qua, tránh đi qua đi lại
    // filter nay chi chay 1 lan cho moi request
    private final JwtService jwtService;
    private final CustomUserDetailService customUserDetailService;

    public JwtFilter(JwtService jwtService, CustomUserDetailService customUserDetailService) {
        this.jwtService = jwtService;
        this.customUserDetailService = customUserDetailService;
    }


    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");

        String path = request.getServletPath();
        if (path.equals("/api/auth/login") || path.equals("/api/auth/register")) {
            filterChain.doFilter(request, response);
            return;
        }


        //Lấy header và kiểm tra nếu ko có jwt gọi filterChain để đi tiếp
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        //bỏ chữ bearer (7 kí tự)
        String jwt = authHeader.substring(7);
        String user = jwtService.extractUser(jwt);

        //Chua co authentication trong context
        //lay ten người dùng và kểm tra xem đã được xác thực chưa(nếu rồi thì khỏi)
        if (user != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            CustomUserDetail customUserDetail = (CustomUserDetail) customUserDetailService.loadUserByUsername(user); //lay User ra từ db

            //kiểm tra xem còn hạn không
            if (jwtService.isTokenValid(jwt, customUserDetail)) {
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        customUserDetail, null, customUserDetail.getAuthorities()
                );

                authToken.setDetails( //ghi lại thông tin phụ về kết nối như IP, ID phiên làm việc
                        new WebAuthenticationDetailsSource().buildDetails(request)
                );

                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        filterChain.doFilter(request, response);

    }
}
