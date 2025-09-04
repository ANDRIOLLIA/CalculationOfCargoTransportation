package org.example.service;

import org.example.model.Package;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@org.springframework.stereotype.Service
public class Service {
    public ResponseEntity<Package> create(org.example.model.Package currentPackage){
        Package.addPackage(currentPackage);
        System.out.println("Сохранение Package - " + currentPackage);
        return new ResponseEntity<> (currentPackage, HttpStatus.OK);
    }
}
