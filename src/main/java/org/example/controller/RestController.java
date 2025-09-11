package org.example.controller;

import org.example.model.ResponseCreateCenter;
import org.example.service.Service;
import org.example.model.Package;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@org.springframework.web.bind.annotation.RestController

public class RestController {
    private final Service service;

    public RestController(Service service) {
        this.service = service;
    }

    @PostMapping("/createPackage")
    public ResponseEntity<Package> createPackage(@RequestBody Package currentPackage){
        return service.create(currentPackage);
    }

    @PostMapping("/createPackages")
    public ResponseEntity<List<Package>> createPackages(@RequestBody List<Package> packages){
        return service.createPackages(packages);
    }

    @PostMapping("/createOrder")
    public ResponseEntity<ResponseCreateCenter> createOrder(@RequestBody Map<String, Object> request){
        return service.createOrder(request);
    }
}