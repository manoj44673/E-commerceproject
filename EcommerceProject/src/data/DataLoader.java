package data;

import model.Item;
import java.io.*;
import java.util.*;

public class DataLoader {

    public static Map<Integer, Item> loadProducts(String file) throws Exception {
        Map<Integer, Item> products = new HashMap<>();
        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;
        
        while ((line = br.readLine()) != null) {
            String[] p = line.split(",");
            products.put(Integer.parseInt(p[0]),
                    new Item(Integer.parseInt(p[0]), p[1], p[2],
                            Double.parseDouble(p[3])));
        }
        br.close();
        return products;
    }

    public static Map<String, Double> loadCoupons(String file) throws Exception {
        Map<String, Double> coupons = new HashMap<>();
        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;

        while ((line = br.readLine()) != null) {
            String[] c = line.split(",");
            coupons.put(c[0], Double.parseDouble(c[1]));
        }
        br.close();
        return coupons;
    }
}