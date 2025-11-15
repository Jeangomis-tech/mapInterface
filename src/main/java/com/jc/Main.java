package com.jc;

import java.util.*;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Map<String, Double>  produits = new HashMap<>();
       produits.put("iphone 17 ", 1460.5);
       produits.put("SAMSUNG-GALAXY-S3", 800.00);
       produits.put("Lenovo yoga", 2000.00);
       produits.put("Tele-philips", 600.00);
       produits.put("renault clio", 3400.00);
       //Trouver les

        Map<String, Double> products = produits
                .entrySet()
                .stream()
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

       products.entrySet().forEach(System.out::println);

//       Map<String,Double> troisPlusCher = produits.entrySet().stream()
//               .max(Comparator.comparingDouble(Map.Entry::getValue))
//               .stream().collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
//        System.out.println("Le produit le plus chère  est : " + troisPlusCher);
//        Double prixMoyen = produits.entrySet().stream().collect(Collectors.averagingDouble(Map.Entry::getValue));
//        System.out.println( "Le prix moyen est de " +prixMoyen);
        //ou
       Double moyenPrix = products.values().stream().collect(Collectors.averagingDouble(Double::doubleValue));
        System.out.println(" Le prix moyen avec Value : " + moyenPrix);

        //Chercher le prix de SAMSUNG-GALAXY-S3

        Double prixSamsunGalaxy =  products.get("SAMSUNG-GALAXY-S3");
        System.out.println("Le prix de la samsung galaxy est de : "  + prixSamsunGalaxy + " € ");

        // Les trois produits les plus chères
        Map<String, Double> treeMoreExpensives = produits.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2)-> e1,LinkedHashMap:: new));


        System.out.println("Les trois produits les plus chères sont : " + treeMoreExpensives);

    }
}