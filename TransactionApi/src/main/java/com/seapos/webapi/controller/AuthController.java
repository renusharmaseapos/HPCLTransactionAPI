package com.seapos.webapi.controller;

import com.seapos.webapi.Utility.JWTToken;
import com.seapos.webapi.models.AuthRequest;
import com.seapos.webapi.models.AuthResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
@RequestMapping("webapi/auth")
public class AuthController {

   // private AuthenticationManager authenticationManager;
    @Autowired private JWTToken jwtUtil;
   // @Autowired private UserDetailsService userDetailsService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        String token ="";
        if ("admin".equals(request.getUsername()) && "admin".equals(request.getPassword()) ) {
            token = jwtUtil.generateToken(request.getUsername());
          }
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
