package com.ecommerce.payment.controller;

import com.ecommerce.payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ecommerce/payments")
@RequiredArgsConstructor
public class PaymentController {

//    Method	Endpoint	                        Purpose
//    POST	    /api/payments	                    Initiate payment
//    GET	    /api/payments/{id}	                Get payment
//    GET	    /api/payments/order/{orderId}	    Get order payment
//    POST	    /api/payments/{id}/refund	        Refund payment
//    POST	    /api/payments/webhooks/{provider}	Receive gateway events

    private final PaymentService paymentService;

    @GetMapping("/test")
    public String testPaymentService() {
        return paymentService.testPaymentService();
    }
}
