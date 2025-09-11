package org.example.service;

import org.example.model.Package;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

@org.springframework.stereotype.Service
public class Service {
    public ResponseEntity<Package> create(Package currentPackage){
        Package.addPackage(currentPackage);
        System.out.println("Сохранение Package - " + currentPackage);
        return new ResponseEntity<> (currentPackage, HttpStatus.OK);
    }

    public ResponseEntity<List<Package>> createPackages(List<Package> packages){
        Package.addPackages(packages);
        return new ResponseEntity<> (packages, HttpStatus.OK);
    }

    public ResponseEntity<Map<String, Object>> createOrder(Map<String, Object> request) {
        List<Package> packages = (List<Package>) request.get("packages");
        String currencyName = (String) request.get("currencyName");

        System.out.println("Коробки: " + packages);
        System.out.println("Код валюты: " + currencyName);

        for (int i = 0; i < packages.size(); i++) {
            System.out.println("Текущая коробка: " + packages.get(i));
        }

        return new ResponseEntity<>(request, HttpStatus.OK);
    }
}
