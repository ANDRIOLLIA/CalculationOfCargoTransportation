package org.example.service;

import org.example.model.Package;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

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
}
