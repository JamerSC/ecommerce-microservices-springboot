package com.ecommerce.shipment.controller;

import com.ecommerce.shipment.service.ShipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ecommerce/shipments")
@RequiredArgsConstructor
public class ShippingController {

//    Method	Endpoint	                    Purpose
//    POST	    /api/shipments	                Create shipment
//    GET	    /api/shipments/{id}	            Get shipment
//    GET	    /api/shipments/order/{orderId}	Get shipment by order
//    GET	    /api/shipments/{id}/tracking	Get tracking history
//    PATCH	    /api/shipments/{id}/status	    Update delivery status

    private final ShipmentService shipmentService;

    @GetMapping("/test")
    public String testShippingService() {
        return shipmentService.testShippingService();
    }
}
