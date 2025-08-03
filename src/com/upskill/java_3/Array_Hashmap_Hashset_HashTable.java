package com.upskill.java_3;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;

public class Array_Hashmap_Hashset_HashTable {
	
	public static void main(String[] args) {
		
		//Array store multiple data using index
		
		int age = 30;													//Variable
		int[] ageVenom = new int[]{25, 32, 29, 23, 19, 18, 28};				//Array
		
		//Array index			   [0] [1] [2] [3] [4] [5]
		
		System.out.println("Student Age : " + ageVenom[1]);
		System.out.println("Total Student : " + ageVenom.length);
		
		
		String[] nameVenom = new String[]{"Siam", "Jui", "Happy", "Fokrul", "Sazu", "Fahim"};
		
		System.out.println("Student Name : " + nameVenom[1]);
		System.out.println("Total Student Name: " + nameVenom.length);
		
		//Multi-Dimentional Array
		int [][] ageVenom2D = { {25, 32, 29, 23},				//[0][0] [0][1] [0][2] [0][3] 
							    {26, 31, 27, 24},				//[1][0] [1][1] [1][2] [1][3]
							    {24, 33, 25, 21}, 				//[2][0] [2][1] [2][2] [2][3]
							    {17, 34, 27, 19} };				//[3][0] [3][1] [3][2] [3][3]
		
		System.out.println("Student Age 2D : " + ageVenom2D[2][2]); 
		
		
		// Hashmap store multipul data using key-value pair, Implementation of Map interface
		
		HashMap<String, Integer> Student = new HashMap<String, Integer>();
		
		Student.put("Siam", 18);
		Student.put("Fahim", 20);
		Student.put("Jui", 23);
		Student.put("Fokrul", 24);
		
		System.out.println("HashMap Student Age : "+ Student.get("Siam"));
		
		//Country, Capital 
		HashMap<String, String> Capital = new HashMap<String, String>();
		
		Capital.put("BD", "Dhaka");
		Capital.put("USA", "Washington DC");
		
		System.out.println("Capital City : " + Capital.get("BD"));
		
		//HashTable store multiple data using key-value pair, No duplicate, also is synchronized (only one thread can be modified)
		
		Hashtable<String, String> Region = new Hashtable<String, String>();
		
		Region.put("BD", "Asia");
		Region.put("USA", "America");
		
		System.out.println("Region : " + Region.get("BD"));
		
		//Hashset store unordered collection containing unique value, Implementation of Set interface
		
		HashSet<String> car = new HashSet<String>();
		
		car.add("BMW");
		car.add("Toyota");
		car.add("Audi");
		car.add("Ford");
		car.add("BMW");
		
		System.out.println("Car : " + car);
	};
}