package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class OrderProcessor {
    static void main() throws FileNotFoundException {
        FileReader reader= new FileReader("C:\\Users\\Administrator\\IdeaProjects\\lab-java-maven\\solution-lab-2.02-maven\\order-data\\src\\main\\java\\org\\example\\order.json");
        Gson gson=new Gson();
        Order order=gson.fromJson(reader, Order.class);
        System.out.println(order.toString());
    }
}
