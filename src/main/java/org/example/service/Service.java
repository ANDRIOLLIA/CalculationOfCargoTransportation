package org.example.service;

import org.example.model.Package;
import org.example.model.ResponseCreateCenter;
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

    public ResponseEntity<ResponseCreateCenter> createOrder(Map<String, Object> request) {
        List<Map<String, Object>> listMaps = (List<Map<String, Object>>) request.get("packages");
        List<Package> listPackages = Package.fromListMapsToListPackages(listMaps);
        String currencyName = (String) request.get("currencyName");

        System.out.println("Коробки: " + listMaps);
        System.out.println("Код валюты: " + currencyName);

        double totalPriceWeight = 0;
        double totalPriceMeter = 0;
        double totalPriceSizes = 0;
        for (Package currentPackage : listPackages){
            totalPriceWeight += currentPackage.getWeight() * Package.priceOneGram;
            totalPriceMeter += currentPackage.getLength() * currentPackage.getWidth() * Package.priceOneMetre;
            totalPriceSizes+=(currentPackage.getHeight() * currentPackage.getLength() * currentPackage.getWeight() * Package.priceOneMetre);
            System.out.println("Текущая коробка: " + currentPackage);
        }
        totalPriceWeight = (int) (totalPriceWeight * 1000);
        System.out.println("Общая стоимость заказа по весу: " + (int) totalPriceWeight);
        System.out.println("Общая стоимость заказа по метру: " + (int) totalPriceMeter);

        double totalPrice = totalPriceWeight > totalPriceSizes ? totalPriceWeight : totalPriceSizes;
        ResponseCreateCenter responseCreateCenter = new ResponseCreateCenter(totalPrice, currencyName);
        return new ResponseEntity<>(responseCreateCenter, HttpStatus.OK);
    }
}