package com.finance.app.financial_planner.service;

import com.finance.app.financial_planner.dto.LoginRequestDTO;
import com.finance.app.financial_planner.dto.LoginResponseDTO;
import com.finance.app.financial_planner.dto.RegisterUsersRequestDTO;
import com.finance.app.financial_planner.dto.RegisterUsersResponseDTO;
import com.finance.app.financial_planner.entity.Users;
import com.finance.app.financial_planner.exception.UnAuthorizeException;
import com.finance.app.financial_planner.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final LogService logService;

    public LoginResponseDTO login(String uuid, LoginRequestDTO requestDTO){
        logService.traceLog(uuid, "Login", requestDTO);
        Users users = usersRepository.findByUsername(requestDTO.getUsername())
                .orElseThrow(() -> new UnAuthorizeException(
                        uuid,
                        "Username "+requestDTO.getUsername()+" not found",
                        HttpStatus.UNAUTHORIZED.value()));

        if (!passwordEncoder.matches(requestDTO.getPassword(), users.getPassword())){
            throw new UnAuthorizeException(uuid, "Username or password is incorrect", HttpStatus.UNAUTHORIZED.value());
        }
        String token = jwtService.generateToken(users);
        return LoginResponseDTO.builder()
                .token(token)
                .build();
    }

    public RegisterUsersResponseDTO register(String uuid, RegisterUsersRequestDTO requestDTO){
        logService.traceLog(uuid, "Register", requestDTO);
        Users users = new Users();
        users.setUsername(requestDTO.getUsername());
        users.setFullName(requestDTO.getFullName());
        String hashPassword = passwordEncoder.encode(requestDTO.getPassword());
        users.setPassword(hashPassword);
        users.setCreatedAt(LocalDateTime.now());
        Users save = usersRepository.save(users);
        logService.traceLog(uuid, "Register - Response", save);
        return new RegisterUsersResponseDTO(users.getId(), users.getUsername(), users.getFullName(), users.getCreatedAt());
    }
}
