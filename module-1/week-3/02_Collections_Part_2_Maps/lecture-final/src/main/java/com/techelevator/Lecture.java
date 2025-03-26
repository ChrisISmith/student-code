package com.techelevator;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Lecture {

	public static void main(String[] args) {

		System.out.println("####################");
		System.out.println("        MAPS");
		System.out.println("####################");
		System.out.println();

		// Order is not guaranteed
		// Are made up of key-value pairs, each with their own datatype
		// Keys are unique
		// Values can be duplicated
		// Are faster for searching via a technique called hashing

		// "Dan" -> hashing algorithm -> 1
		// "Sheila" -> hashing algorithm -> 5

		Map<String, Integer> namesToZipCodes = new HashMap<>();

		namesToZipCodes.put("Bobby", 41157);
		namesToZipCodes.put("Dan", 15202);
		namesToZipCodes.put("Sheila", 90216);
		namesToZipCodes.put("Dan", 15201);

		int dansZipCode = namesToZipCodes.get("Dan");

		if (namesToZipCodes.containsKey("Dan")) {
			System.out.println("Dan is in the map");
		}

		namesToZipCodes.remove("Dan"); // removes the entire Entry for Dan, both key and value

		for (String name : namesToZipCodes.keySet()) {
			Integer zipCode = namesToZipCodes.get(name);

			System.out.println(name + " -> " + zipCode);
		}

		for (Map.Entry<String, Integer> entry : namesToZipCodes.entrySet()) {
			String name = entry.getKey();
			Integer zipCode = entry.getValue();

			System.out.println(name + " -> " + zipCode);
		}


		System.out.println("####################");
		System.out.println("        SETS");
		System.out.println("####################");
		System.out.println();

		// Order is not guaranteed
		// Values are unique
		// Are faster for searching via a technique called hashing

		Set<String> names = new HashSet<>();

		names.add("Dan");
		names.add("Sheila");
		names.add("Bobby");
		names.add("Dan");

		String[] namesArray = { "Dan", "Sheila", "Bobby", "Dan"};
		Set<String> namesSet = new HashSet<>();
		for (int i = 0; i < namesArray.length; i++) {

			boolean wasAdded = namesSet.add(namesArray[i]);
			if (!wasAdded) {
				// we've got a duplicate
			}
		}
		if (namesSet.size() < namesArray.length) {
			// def have a duplicate
		}

		names.remove("Dan");

		if (names.contains("Dan")) {

		}

		for (String currName : names) {
			System.out.println(currName);
		}

	}

}
