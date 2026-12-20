package com.ecommerce.user.service;

import com.ecommerce.user.dto.authentication.ChangePasswordDto;
import com.ecommerce.user.dto.user.UserDto;
import com.ecommerce.user.dto.user.UserUpdateDto;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class SelfServiceImpl implements SelfService {

    @Override
    public UserDto updateMyAccount(UserUpdateDto dto, Authentication authentication) {
        return null;
    }

    @Override
    public void changeMyPassword(ChangePasswordDto dto, Authentication authentication) {

    }

    @Override
    public void deactivateMyAccount(Authentication authentication) {

    }
}
