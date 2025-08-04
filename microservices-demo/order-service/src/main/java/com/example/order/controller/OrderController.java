package com.example.order.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class OrderController {
  @Autowired
  private RestTemplate restTemplate;

  @GetMapping("/orders")
  public String getOrders() {
    String productServiceUrl = "http://product-service/products";
    try {
      String products = restTemplate.getForObject(productServiceUrl, String.class);
      return "[{\"id\":1,\"item\":\"Laptop\",\"products\":" + products + "},{\"id\":2,\"item\":\"Phone\",\"products\":" + products + "}]";
    } catch (Exception e) {
      return "[{\"id\":1,\"item\":\"Laptop\",\"products\":\"Error fetching products\"},{\"id\":2,\"item\":\"Phone\",\"products\":\"Error fetching products\"}]";
    }
  }
}
