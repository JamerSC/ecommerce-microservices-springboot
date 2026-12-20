package com.ecommerce.notification.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {
    @Override
    public String getTestNotification() {
        return "Test Notification Service";
    }
}
