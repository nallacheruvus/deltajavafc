package com.sa.sea;

public sealed class MyParCls permits MyClassA,MyClassB {
	public void metha() {
		System.out.println(Math.sqrt(2));
	}
}
