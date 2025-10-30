package com.sa.db;

import java.util.List;
import java.util.Scanner;

import com.sa.recs.Register;

public final class MnClsATesterDb extends DbHelper {
static Scanner scan=new Scanner(System.in);
	public static void main(String[] args) {
		DbHelper dbh=new DbHelper();
		String rep="Y";
		System.out.println("Welcome to Db scanner");
		MyClassHelper h=new MyClassHelper();
		while(rep.equals("Y")) {
			System.out.println("What do you want to do with the table register");
			System.out.println("Enter V to view the rows\nEnter I to insert a new row\nEnter U to update a row\nEnter D to delete a row");
			System.out.println("");
			System.out.println("");
			System.out.println("");
			String ans=scan.nextLine().toUpperCase();
			if(ans.equals("V")) {
				MyClassHelper.methAa(dbh);
			}
			else if(ans.equals("I")){
				MyClassHelper.inps(dbh, scan);
			}
			else if(ans.equals("U")) {
				MyClassHelper.upps(dbh, scan);
			}
			else if(ans.equals("D")) {
				MyClassHelper.delRec(dbh, scan);
			}
			else {
				System.out.println("Invalid choice break");
			}
			System.out.println("Do you want to continue scouring table type y to continue or any other letter to stop");
			rep=scan.nextLine().toUpperCase();
		}	
	}
}
