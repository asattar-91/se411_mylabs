package edu.psu.se411;

import edu.psu.se411.exceptions.InvalidAgeException;

public class EX1 {
    static void checkAge(int age) throws InvalidAgeException {
		if (age < 18) {
			throw new InvalidAgeException("Invalid age: " + age);
		}
		System.out.println("Age is valid: " + age);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			checkAge(15);
		} catch (InvalidAgeException e) {
			System.out.println(e.getMessage());
		}

	}

}
