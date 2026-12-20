package com.ecommerce.shipping.controller;

import com.ecommerce.shipping.service.ShippingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ecommerce/shipping")
@RequiredArgsConstructor
public class ShippingController {

//    Method	Endpoint	                    Purpose
//    POST	    /api/shipments	                Create shipment
//    GET	    /api/shipments/{id}	            Get shipment
//    GET	    /api/shipments/order/{orderId}	Get shipment by order
//    GET	    /api/shipments/{id}/tracking	Get tracking history
//    PATCH	    /api/shipments/{id}/status	    Update delivery status

    private final ShippingService shippingService;

    @GetMapping("/test")
    public String testShippingService() {
        return shippingService.testShippingService();
    }
}
