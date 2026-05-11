package com.example;

import java.util.List;



public class Solution {
    public static void task01(){
        
        Client client = new Client();
        List<Vitamin> vitaminList = client.getVitams();

        int n = vitaminList.size();
        Vitamin maxi = vitaminList.get(0);
        for ( int i = 1; i < n; i++){
            if(vitaminList.get(i).getPrice() > maxi.getPrice()){
                maxi = vitaminList.get(i);
            }
        }
        System.out.printf("%s %f\n", 
        maxi.getName(), 
        maxi.getPrice());
    }
}
