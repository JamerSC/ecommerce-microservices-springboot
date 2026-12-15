package com.ecommerce.notification.controller;

import com.ecommerce.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ecommerce/notifications")
@RequiredArgsConstructor
public class NotificationController {

/*  Method	Endpoint	                        Purpose
    GET	    /api/notifications	                Get notifications
    PATCH	/api/notifications/{id}/read	    Mark as read
    POST	/api/notifications/send	            Send notification (internal/admin)
    */

    private final NotificationService notificationService;

    @GetMapping("/test")
    public String testNotification() {
        return notificationService.getTestNotification();
    }
}
