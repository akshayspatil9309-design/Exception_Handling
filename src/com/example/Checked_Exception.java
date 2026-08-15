package com.example;

import java.io.IOException;
import java.util.Scanner;

public class Checked_Exception {

	public static void main(String[] args) {
/*
          try
          {
		   FileReader fr=new FileReader("temp.txt");
          }
          catch(Exception e)
          {
        	  e.printStackTrace();
        	  System.out.println(e);
          }
*/
		
		Scanner sc=new Scanner(System.in);
		
		try
		{
		System.out.println("Enter the Integer NUmber");
		int a=sc.nextInt();
		
		System.out.println("Given Inout "+a);
		
 		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
