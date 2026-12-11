package com.smartgram.bhayale.controller;

import com.smartgram.bhayale.dto.AuthRequest;
import com.smartgram.bhayale.dto.AuthResponse;
import com.smartgram.bhayale.dto.MemberRegistrationRequest;
import com.smartgram.bhayale.entity.Member;
import com.smartgram.bhayale.entity.RegistrationStatus;
import com.smartgram.bhayale.entity.Role;
import com.smartgram.bhayale.entity.User;
import com.smartgram.bhayale.repository.MemberRepository;
import com.smartgram.bhayale.repository.UserRepository;
import com.smartgram.bhayale.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(AuthenticationManager authenticationManager,
                         UserRepository userRepository,
                         MemberRepository memberRepository,
                         PasswordEncoder passwordEncoder,
                         JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.memberRepository = memberRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid AuthRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        if (authentication.isAuthenticated()) {
            User user = userRepository.findByUsername(request.getUsername()).orElseThrow();
            String token = jwtService.generateToken(user.getUsername(), user.getRole().name());
            return ResponseEntity.ok(new AuthResponse(token, user.getUsername(), user.getRole().name()));
        }
        return ResponseEntity.badRequest().body(Map.of("message", "Invalid credentials"));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid MemberRegistrationRequest request) {
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            return ResponseEntity.badRequest().body(Map.of("message", "Passwords do not match"));
        }
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Username already exists"));
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.MEMBER);

        Member member = new Member();
        member.setFullName(request.getFullName());
        member.setGender(request.getGender());
        member.setDateOfBirth(request.getDateOfBirth());
        member.setAge(request.getAge());
        member.setMobileNumber(request.getMobileNumber());
        member.setEmail(request.getEmail());
        member.setAddress(request.getAddress());
        member.setWardNumber(request.getWardNumber());
        member.setHouseNumber(request.getHouseNumber());
        member.setFamilyId(request.getFamilyId());
        member.setNumberOfFamilyMembers(request.getNumberOfFamilyMembers());
        member.setNumberOfWomen(request.getNumberOfWomen());
        member.setNumberOfChildren(request.getNumberOfChildren());
        member.setNumberOfSeniorCitizens(request.getNumberOfSeniorCitizens());
        member.setOccupation(request.getOccupation());
        member.setFarmer(request.isFarmer());
        member.setLandArea(request.getLandArea());
        member.setLandType(request.getLandType());
        member.setSoilType(request.getSoilType());
        member.setIrrigationType(request.getIrrigationType());
        member.setCurrentCrop(request.getCurrentCrop());
        member.setRegistrationStatus(RegistrationStatus.PENDING);
        member.setUser(user);
        user.setMember(member);

        userRepository.save(user);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Registration submitted successfully. Pending Sarpanch approval.");
        response.put("status", "PENDING");
        return ResponseEntity.ok(response);
    }
}
