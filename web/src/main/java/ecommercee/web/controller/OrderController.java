package ecommercee.web.controller;

import ecommercee.web.dto.OrderRequest;
import ecommercee.web.dto.OrderResponse;
import ecommercee.web.service.CheckoutService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin
public class OrderController {

    private final CheckoutService checkoutService;

    public OrderController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> placeOrder(
            @Valid @RequestBody OrderRequest request) {

        OrderResponse response =
                checkoutService.placeOrder(request);

        return ResponseEntity.ok(response);
    }
}