package com.dev.bank.services;

import java.util.Objects;
import com.dev.bank.models.request.AuthLoginRequest;
import com.dev.bank.models.request.AuthRegisterRequest;
import com.dev.bank.models.response.AuthLoginResponse;
import com.dev.bank.models.response.AuthRegisterResponse;
import com.dev.bank.models.response.BaseResponse;
import com.dev.bank.services.client.AuthenticationService;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    private static final Logger LOGGER = LoggerFactory.getLogger(AuthenticationServiceImpl.class);

    @Override
    public AuthLoginResponse login(AuthLoginRequest request) {
        LOGGER.info("Starting LOGIN process for username: " + request.getUsername());

        AuthLoginResponse response = new AuthLoginResponse();

        final String username = request.getUsername();
        if (Objects.isNull(username) || username.isEmpty()) {
            return (AuthLoginResponse) createValidationFailedResponse(response, "username", "LOGIN");
        }

        final String password = request.getPassword();
        if (Objects.isNull(password) || password.isEmpty()) {
            return (AuthLoginResponse) createValidationFailedResponse(response, "password", "LOGIN");
        }
        if (password.length() < 5) {
            LOGGER.warn("LOGIN Failed: Password too short for user: " + username);
            response.setSuccess(false);
            response.setMessage("Entered password is too short (min 5 chars).");
            return response;
        }

        LOGGER.info("LOGIN Successful for user: " + username);

        response.setSuccess(true);
        response.setMessage("User has been logged in successfully (MOCK)");
        response.setToken("mock-token-2132132132");

        return response;
    }

    @Override
    public AuthRegisterResponse register(AuthRegisterRequest request) {
        AuthRegisterResponse response = new AuthRegisterResponse();

        LOGGER.info("Starting REGISTER process for user: " + request.getUsername());

        if (Objects.isNull(request.getUsername()) || request.getUsername().isEmpty()) {
            return (AuthRegisterResponse) createValidationFailedResponse(response, "username", "REGISTER");
        }

        if (Objects.isNull(request.getPassword()) || request.getPassword().isEmpty()) {
            return (AuthRegisterResponse) createValidationFailedResponse(response, "password", "REGISTER");
        }
        if (request.getPassword().length() < 5) {
            LOGGER.warn("REGISTER Failed: Password too short.");
            response.setSuccess(false);
            response.setMessage("Entered password is too short (min 5 chars).");
            return response;
        }

        if (Objects.isNull(request.getEmail()) || request.getEmail().isEmpty()) {
            return (AuthRegisterResponse) createValidationFailedResponse(response, "email", "REGISTER");
        }
        if (!request.getEmail().contains("@")) {
            LOGGER.warn("REGISTER Failed: Invalid email format.");
            response.setSuccess(false);
            response.setMessage("Email format is invalid.");
            return response;
        }


        if (Objects.isNull(request.getBirthday()) || request.getBirthday().isEmpty()) {
            return (AuthRegisterResponse) createValidationFailedResponse(response, "birthday", "REGISTER");
        }

        if (!Objects.isNull(request.getPhoneNumber()) && !request.getPhoneNumber().isEmpty()) {
            LOGGER.info("REGISTER: Phone number provided: " + request.getPhoneNumber());
        }

        LOGGER.info("REGISTER Successful for user: " + request.getUsername());

        response.setSuccess(true);
        response.setMessage("User " + request.getUsername() + " has been successfully registered (MOCK).");

        return response;
    }

    private BaseResponse createValidationFailedResponse(BaseResponse response, String fieldName, String context) {
        LOGGER.warn(context + " Failed: Missing required field '" + fieldName + "'.");

        response.setSuccess(false);
        response.setMessage(fieldName + " field is required.");

        return response;
    }
}