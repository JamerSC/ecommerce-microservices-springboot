package com.ecommerce.cart.controller;

import com.ecommerce.cart.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ecommerce/carts")
@RequiredArgsConstructor
public class CartController {

//    Method	Endpoint	            Purpose
//    GET	    /api/cart	            Get current cart
//    POST	    /api/cart/items	        Add product
//    PUT	    /api/cart/items/{id}	Change quantity
//    DELETE	/api/cart/items/{id}	Remove item
//    DELETE	/api/cart	            Clear cart
//    POST	    /api/cart/checkout	    Start checkout

    private final CartService cartService;

    @GetMapping("/test")
    public String testCart() {
        return cartService.getTestCart();
    }
}
