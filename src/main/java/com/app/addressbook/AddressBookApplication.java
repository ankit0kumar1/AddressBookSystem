package com.app.addressbook;


import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import com.app.addressbook.service.*;
import com.app.addressbook.model.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AddressBookApplication {

	public static void main(String[] args) {
		SpringApplication.run(AddressBookApplication.class, args);

		Scanner scanner = new Scanner(System.in);

		System.out.println("Welcome to Address Book Program");

		System.out.print("Enter First Name: ");
		String firstName = scanner.nextLine();

		System.out.print("Enter Last Name: ");
		String lastName = scanner.nextLine();

		System.out.print("Enter Address: ");
		String address = scanner.nextLine();

		System.out.print("Enter City: ");
		String city = scanner.nextLine();

		System.out.print("Enter State: ");
		String state = scanner.nextLine();

		System.out.print("Enter Zip: ");
		String zip = scanner.nextLine();

		System.out.print("Enter Phone Number: ");
		String phone = scanner.nextLine();

		System.out.print("Enter Email: ");
		String email = scanner.nextLine();

		// UC:2
		Person person = new Person(firstName, lastName, address, city, state, zip, phone, email);

		AddressBook addressBook = new AddressBook();

		addressBook.addContact(person);

	}

}
