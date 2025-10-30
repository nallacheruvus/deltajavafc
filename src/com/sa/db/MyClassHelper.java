package com.sa.db;

import java.util.List;
import java.util.Scanner;

import com.sa.recs.Register;

public class MyClassHelper {
	public static void inps(DbHelper dbh,Scanner scan) {
		System.out.println("Enter new Id");
		var id=Integer.valueOf(scan.nextLine());
		System.out.println("Enter new name");
		var name=scan.nextLine();
		System.out.println("Enter new mobile");
		var mobile=scan.nextLine();
		System.out.println("Enter new desig");
		var desig=scan.nextLine();
		dbh.insRec(new Register(id, name, mobile, desig));
	}
	
	public static void methAa(DbHelper dbh) {
		List<Register> lir=dbh.retRegs();
		lir.stream().forEach(n->{
			System.out.println(n);
		});
	}
	
	public static void upps(DbHelper dbh,Scanner scan) {
		System.out.println("Enter new Id");
		var id=Integer.valueOf(scan.nextLine());
		System.out.println("Enter new name");
		var name=scan.nextLine();
		System.out.println("Enter new mobile");
		var mobile=scan.nextLine();
		System.out.println("Enter new desig");
		var desig=scan.nextLine();
		dbh.upRec(new Register(id, name, mobile, desig));
	}

	public static void delRec(DbHelper dbh,Scanner scan) {
		System.out.println("Enter new Id");
		var id=Integer.valueOf(scan.nextLine());
		dbh.delRec(id);
	}
}
