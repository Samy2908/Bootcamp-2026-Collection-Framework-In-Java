package com.List;

import java.util.ArrayList;
import java.util.Iterator;

public class Iterator_In_Java {

	public static void main(String[] args) {
		ArrayList<String> obj = new ArrayList<String>();
		obj.add("selenium");
		obj.add("Grid");
		obj.add("Qtp");
		obj.add("Postman");
		obj.add("JMeter");
		obj.add("Appium");
		
		Iterator <String> itr = obj.iterator();
		while(itr.hasNext()) {
			String val = itr.next();
			System.out.println("Element is: " + val);
		}

	}

}
