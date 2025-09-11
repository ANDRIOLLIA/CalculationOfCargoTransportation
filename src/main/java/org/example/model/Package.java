package org.example.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Package {
    private  int weight;
    private  int width;
    private int length;
    private int height;
    private static List<Package> packages = new ArrayList<>();
    public final static double priceOneGram = 0.1;
    public final static double priceOneMetre = 10_000;

    public Package(){};

    public Package(int weight, int width, int length, int height) {
        this.weight = weight;
        this.width = width;
        this.length = length;
        this.height = height;
    }

    public static void addPackage(Package currentPackage){
        packages.add(currentPackage);
    }

    public static void addPackages(List<Package> packages){
        packages.addAll(packages);
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public static List<Package> getPackages() {
        return packages;
    }

    public static List<Package> fromListMapsToListPackages(List<Map<String, Object>> listMaps){
        List<Package> listPackage = new ArrayList<>();
        //TODO преобразование
        for (Map<String, Object> currentMap : listMaps){
            int weight = (int) currentMap.get("weight");
            int length = (int) currentMap.get("length");
            int width = (int) currentMap.get("width");
            int height = (int) currentMap.get("height");
            Package currentPackage = new Package(weight, length, width, height);
            listPackage.add(currentPackage);
        }

        return listPackage;
    }

    @Override
    public String toString() {
        return "Package{" +
                "weight=" + weight +
                ", width=" + width +
                ", length=" + length +
                ", height=" + height +
                '}';
    }
}
//негiр прiнц твою мать
//новi альбiм наiнмаеса каl ангiл