/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.unittestandgitdemo;
import java.util.Arrays;
import javax.swing.JOptionPane;
import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class UnitTestAndGitDemo {
    
    

    public static void main(String[] args) {

        String [] Cities = {"Cape Town", "Johannesburg", "Port Elizabeth"};
    
        String [] VehicleTypes = {"Car", "Motorbike"}; 
        
        Scanner sc = new Scanner(System.in);
        
        int [] [] accid = popCity(Cities, VehicleTypes, sc);
        
        int [] cityTotals = calculateCityTotals(Cities, VehicleTypes, accid);
        
        String maxCity = getHighCity(Cities, cityTotals);
        
//        System.out.println("Please Enter Non-Negative Vehicle Incident Numbers");
        
        
        
        
        
        printReport(accid, cityTotals, maxCity, Cities);
        
        
    }
    
    public static int[][] popCity(String[] Cities, String[] VehicleTypes, Scanner sc){
    
        int [] [] accid = new int [Cities.length][VehicleTypes.length];
        
        for(int city = 0; city < Cities.length; city++){
            
            for (int v = 0; v < VehicleTypes.length; v++){
                
                accid[city][v] = readNNi(sc, "Enter Number of " + VehicleTypes[v] + " accidents in " + Cities[city]);
                                
            }
        }
        return accid;
    }
    
    public static int addEm(int a, int b){
        return a+b;
    }
    
    public static int[]calculateCityTotals(String[] Cities, String[] VehicleTypes, int[][] accid){// () <- Parameter, ie. (a, b, c)
        int [] cityTotals = new int[Cities.length];
        
        for (int city = 0; city < Cities.length; city++){
            
            int cityTotal = 0;
            
            for (int v = 0; v < VehicleTypes.length; v++){
                cityTotal+= accid[city][v];
            }
            cityTotals[city] = cityTotal;
            System.out.println(cityTotals);
        }
        return cityTotals;
    }
    
    public static String getHighCity(String[] Cities, int[] cityTotals){
        int maxVal = 0;
        int maxValIndex = 0;
        for (int i = 0; i < cityTotals.length; i++){
            if (cityTotals[i] > cityTotals[maxValIndex]){
                maxValIndex = i;
            }
        }
        
        String maxCity = Cities[maxValIndex];
        
        return maxCity;
    }
    
    

    
    // Get an input from user
    private static int readNNi(Scanner sc, String prmpt){
        System.out.println(prmpt);
        int val = 0;
        if (sc.hasNext()){
            val = sc.nextInt();
            return val;
        } else{
            System.out.println("Please Enter a Number");
            val = sc.nextInt();
        }
        return val;
    }
    
    private static void printReport(int [][] accid, int []cityTotals, String maxCity, String[] Cities){
        
        System.out.printf("%-15s,%10s,%12s", "City", "Car", "Motorbike");
        
        for (int city = 0; city < accid.length; city++){
            
            System.out.print(Cities[city] + ",");
            
            for (int v = 0; v < accid[0].length; v++){
                System.out.print(accid[city][v] + ",");
            }
                
                
                
        }
        
        for (int city = 0; city < cityTotals.length; city++){
            System.out.println("The total for " + Cities[city] + ": " + cityTotals[city]);
        }
        
        System.out.println("The city with the highest amount of accidents is " + maxCity);
        
    }
}

  