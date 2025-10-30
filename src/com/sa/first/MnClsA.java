package com.sa.first;

import java.util.function.BiFunction;

import com.sa.recs.Register;
import com.sa.sea.MyClassA;

public class MnClsA {
	public static void main(String[] args) {
		for (int i = 0; i <100; i++) {
			var n=new MyClassN();
			
		}
	}

	private static void methB() {
		Register r=new Register(11, "Jayanth", "9383837373", "DBA");
		System.out.println(r);
		System.out.println(r.id()+" "+r.name()+" "+r.mobile()+" "+r.desig());
	}

	private static void methA() {
		BiFunction<Integer,Integer, Integer> biFun=MyArith::addNums;
		int res=biFun.apply(21, 22);
		System.out.println(res);
		MyClassA a=new MyClassA();
		a.metha();
	}

}
