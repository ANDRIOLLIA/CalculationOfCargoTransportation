package org.example.service;

import org.example.model.Destination;
import org.example.model.Package;
import org.example.model.ResponseCreateOrder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

@org.springframework.stereotype.Service
public class Service {
    public ResponseEntity<Package> create(Package currentPackage) {
        Package.addPackage(currentPackage);
        System.out.println("Сохранение Package - " + currentPackage);
        return new ResponseEntity<>(currentPackage, HttpStatus.OK);
    }

    public ResponseEntity<List<Package>> createPackages(List<Package> packages) {
        Package.addPackages(packages);
        return new ResponseEntity<>(packages, HttpStatus.OK);
    }

    public static double calculateHaversineDistance(double lat1, double lon1, double lat2, double lon2) {
        final double R = 6371; // Радиус Земли в км

        // Переводим градусы в радианы
        double lat1Rad = Math.toRadians(lat1);
        double lon1Rad = Math.toRadians(lon1);
        double lat2Rad = Math.toRadians(lat2);
        double lon2Rad = Math.toRadians(lon2);

        // Разница координат
        double dLat = lat2Rad - lat1Rad;
        double dLon = lon2Rad - lon1Rad;

        // Формула гаверсинусов
        double a = Math.pow(Math.sin(dLat / 2), 2)
                + Math.cos(lat1Rad) * Math.cos(lat2Rad)
                * Math.pow(Math.sin(dLon / 2), 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        double distance = R * c;

        return distance;
    }

    public ResponseEntity<ResponseCreateOrder> createOrder(Map<String, Object> request) {
        List<Map<String, Object>> listMaps = (List<Map<String, Object>>) request.get("packages");
        List<Package> listPackages = Package.fromListMapsToListPackages(listMaps);

        String currencyName = (String) request.get("currencyName");

        Map<String, Object> mapDestination = (Map<String, Object>) request.get("destination");
        Destination destination = Destination.fromMapToDestination(mapDestination);
        Map<String, Object> mapDeparture = (Map<String, Object>) request.get("departure");

        System.out.println("Коробки: " + listMaps);
        System.out.println("Код валюты: " + currencyName);
        System.out.println("Координаты Сочи: " + destination);
        System.out.println("Координаты Москвы: " + mapDeparture);

        double totalPriceWeight = 0;
        double totalPriceSize = 0;

        for (Package currentPackage : listPackages) {
            totalPriceWeight += currentPackage.getWeight() * Package.priceOneGram;
            totalPriceSize += currentPackage.getLength() * currentPackage.getWidth() * currentPackage.getHeight() * Package.priceOneMetre;
            System.out.println("Текущаякоробка:" + currentPackage);
        }

        totalPriceWeight = (int) (totalPriceWeight * 1000);
        double totalPrice = totalPriceWeight > totalPriceSize ? totalPriceWeight : totalPriceSize;

        System.out.println("Общая стоимость заказа: " + (int) totalPrice + " руб.");

        ResponseCreateOrder responseCreateOrder = new ResponseCreateOrder(totalPrice, currencyName);
        return new ResponseEntity<>(responseCreateOrder, HttpStatus.OK);
    }
}