package com.sa.db;

public record RegDetView(int id,String name,String mobile,String desig,String address) {
	@Override
	public final String toString() {
		String fin=String.format("%d\t%s\t%s\t%s\t%s", id,name,mobile,desig,address);
		return fin;
	}
}
