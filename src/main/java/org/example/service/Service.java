package org.example.service;

import org.example.model.Departure;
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

    //TODO получение и вывод map
    public ResponseEntity<ResponseCreateOrder> createOrder(Map<String, Object> request) {
        List<Map<String, Object>> listMaps = (List<Map<String, Object>>) request.get("packages");
        List<Package> listPackages = Package.fromListMapsToListPackages(listMaps);

        String currencyName = (String) request.get("currencyName");

        Map<String, Object> mapDestination = (Map<String, Object>) request.get("destination");
        Destination destination = Destination.fromMapToDestination(mapDestination);

        Map<String, Object> mapDeparture = (Map<String, Object>) request.get("departure");
        Departure departure = Departure.fromMapToDeparture(mapDeparture);

        System.out.println("Коробки: " + listMaps);
        System.out.println("Код валюты: " + currencyName);
        System.out.println("Координаты Сочи: " + destination);
        System.out.println("Координаты Москвы: " + departure);

        double totalPriceWeight = 0;
        double totalPriceSizes = 0;
        for (int i = 0; i < listPackages.size(); i++) {
            Package currentPackage = listPackages.get(i);
            totalPriceWeight += currentPackage.getWeight() * Package.priceOneGram;
            totalPriceSizes +=
                    (currentPackage.getHeight() * currentPackage.getLength() * currentPackage.getWidth())
                            * Package.priceOneMetre;
            System.out.println("Текущая коробка: " + currentPackage);
        }
        totalPriceWeight = (int) (totalPriceWeight * 1000);

        double distance = calculateHaversineDistance(
                destination.getLatitude(), destination.getLongitude(), departure.getLatitude(), departure.getLongitude());
        System.out.println("Расстояние в км от Сочи до Москвы: " + distance);

        //TODO каждые 450 км необходимо считать цену всего груза
        double totalPrice = totalPriceWeight > totalPriceSizes ? totalPriceWeight : totalPriceSizes;
        totalPrice *= distance % 450 == 0 ? distance / 450 : distance / 450 + 1;
        System.out.println("Общая стоимость заказа: " + (int) totalPrice + " руб.");

        ResponseCreateOrder responseCreateOrder = new ResponseCreateOrder(totalPrice, currencyName);
        return new ResponseEntity<>(responseCreateOrder, HttpStatus.OK);
    }
}