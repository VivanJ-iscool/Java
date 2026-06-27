/******************************************************************************
Name: Vivan J
Course Code: ICS3U0
Assignment Title: Arrays Assignment
Date Completed: Sunday, April 13th

Program Description: This project is a phonebook project, where you can store the information of a tiktok user
, email, phone number, first name, last name and gmaer tag

*******************************************************************************/


//PhoneBookMain class file (just with add)
import java.io.*;
import java.util.Scanner;

class Main{

	static Scanner kb;           // a global variable 

public static void main (String[] args){
		String line;
		String line2;
		kb = new Scanner (System.in);
        //System.out.println ("hello world2");

		int choice = 0;
		String name = "";
		String num = "";
		String email = "";
		String lastName = "";
		String gamerTag = "";
		String tiktokUser = "";
		
		
		
		

		System.out.println ("Welcome to Vivan's greatest Phonebook!");
		System.out.println ();

        MyPhoneBook pb = new MyPhoneBook(); //instantiate MyPhoneBook object
		pb.read();
		



		while (true)
		{

			
			System.out.println ("1) Add New Contact");
			System.out.println ("2) Look Up");
			System.out.println ("3) Edit Contact");
			System.out.println ("4) Remove");
			System.out.println ("5) View All");
			System.out.println ("6) Exit");

			System.out.print ("Please enter your choice (1-6):");
			choice = kb.nextInt ();
			kb.nextLine();//flush enter character
			if (choice <1 || choice > 6)
			{
				System.out.println ("Error, please try again!");
			}
			else
			{
				switch (choice)
				{
				case 1:
//System.out.println ("Add option");
					System.out.print ("Enter first name: ");
					System.out.println();
					name = kb.nextLine();   
					
					System.out.print ("Enter last name: ");
					System.out.println();
					lastName = kb.nextLine();
					
					System.out.print ("Enter email: ");
					System.out.println();
					email = kb.nextLine();
					
					System.out.print ("Enter phone number: ");
					System.out.println();
					num = kb.nextLine();
					
					System.out.print ("Enter tiktok username: ");
					System.out.println();
					tiktokUser = kb.nextLine();
					
					System.out.print ("Enter gamer tag: ");
					System.out.println();
					gamerTag = kb.nextLine();

					pb.add (name, num, lastName, email, tiktokUser, gamerTag);
					System.out.println();
					break;

				case 2: //pb case for lookup method (name and email)

                    System.out.print("Enter first name to search: ");
                    name = kb.nextLine();

                    String[][] results;
                    results = pb.lookUp(name, "");

                    boolean found = false;

                    for (int i = 0; i < pb.getSize(); i++){

                        if (results[i][0] != null){
                            found = true;

                            System.out.println("First Name: " + results[i][0]);
                            System.out.println("Last Name: " + results[i][1]);
                            System.out.println("Email: " + results[i][2]);
                            System.out.println("Phone Number: " + results[i][3]);
                            System.out.println("TikTok: " + results[i][4]);
                            System.out.println("Gamer Tag: " + results[i][5]);
                            System.out.println();
        }
    }

    if (!found){
        System.out.println("Contact not found.");
    }

    break;

				case 3: //pb case for edit method

                    System.out.print("Enter new first name: ");
                    name = kb.nextLine();
                    System.out.print("Enter new last name: ");
                    lastName = kb.nextLine();
                    System.out.print("Enter new email: ");
                    email = kb.nextLine();
                    System.out.print("Enter new phone number: ");
                    num = kb.nextLine();
                    System.out.print("Enter new TikTok username: ");
                    tiktokUser = kb.nextLine();
                    System.out.print("Enter new gamer tag: ");
                    gamerTag = kb.nextLine();


                    if (pb.edit(name, lastName, num, email, tiktokUser, gamerTag)){
                        System.out.println("Contact edited.");
                    }
                    
                    else{
                        System.out.println("Contact not found.");
                    }

                    break;

				
				case 4:

                    System.out.print("Enter first name to remove: ");
                    name = kb.nextLine();
                    System.out.print("Enter last name to remove: ");
                    lastName = kb.nextLine();
                    
                    if (pb.remove(name, lastName)){
                        System.out.println("Contact deleted.");
                    }
                    
                    else{
                        System.out.println("Contact not found.");
                    }
                    
                    break;

				case 5: //pb case for view all

                    String[][] allContacts;//need seperate 2D array for view all
                    allContacts = pb.viewAll();

                    for (int i = 0; i < pb.getSize(); i++){

                        System.out.println("First Name: " + allContacts[i][0]);
                        System.out.println("Last Name: " + allContacts[i][1]);
                        System.out.println("Email: " + allContacts[i][2]);
                        System.out.println("Phone Number: " + allContacts[i][3]);
                        System.out.println("TikTok: " + allContacts[i][4]);
                        System.out.println("Gamer Tag: " + allContacts[i][5]);
                        System.out.println();
                    }

                    break;
				
				case 6: //pb case for exit
                    pb.write();
                    System.out.println("Exiting program.");
                    System.exit(0);
                    break;
				    
				    
				    
				    
				    
				}//switch statement
			}//else
		}//while true

	}//end of main

}//end of class
