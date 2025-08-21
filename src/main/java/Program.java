package com.cognizant.javaapp202.main;
import com.cognizant.javaapp202.operation.PriyankaDivision;
public class Program{
    public static void main(String[] args){
        PriyankaDivision priyankaDivision = new PriyankaDivision();
       
        int result = priyankaDivision.divide(20,4);
        System.out.println(result);
    }
}