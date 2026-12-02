package com.ecommerce.user.service;

import com.ecommerce.user.dto.authentication.ChangePasswordDto;
import com.ecommerce.user.dto.user.UserDto;
import com.ecommerce.user.dto.user.UserUpdateDto;
import org.springframework.security.core.Authentication;

public interface SelfService {

    UserDto updateMyAccount(
            UserUpdateDto dto,
            Authentication authentication
    );

    void changeMyPassword(
            ChangePasswordDto dto,
            Authentication authentication
    );

    void deactivateMyAccount(Authentication authentication);
}
