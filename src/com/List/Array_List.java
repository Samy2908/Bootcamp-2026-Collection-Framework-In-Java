package com.List;
import java.util.ArrayList;

public class Array_List {

	public static void main(String[] args) {
		ArrayList<String> obj = new ArrayList<String>();
		
		obj.add("Selenium");
		obj.add("QTP");
		obj.add("Postman");
		obj.add("JMeter");
		obj.add("Appium");
		

		String output = obj.get(1);
		System.out.println("The output is: " + output);
		
		System.out.println("Elements are: " + obj);
		
		int ListSize = obj.size();
		
		for(int i =0; i < ListSize; i++) {
			System.out.println("Elements in Array List: " + obj.get(i));
		}
		
		System.out.println("====================================");
		
		for (String v : obj) {
			System.out.println("Element is: " + v);
		}
	}

}
