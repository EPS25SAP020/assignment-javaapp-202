package com.cognizant.javaapp202.main;
import com.cognizant.javaapp202.operation.FarhanaDivision;
public class Program{
	public static void main(String[] args){
		FarhanaDivision farhanaDivision = new FarhanaDivision();
		
		int result = farhanaDivision.divide(20,4);
		System.out.println(result);
	}
}