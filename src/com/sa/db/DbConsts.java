package com.sa.db;

public interface DbConsts {
	String cname="com.mysql.cj.jdbc.Driver";
	String conna="jdbc:mysql://localhost:3306/deltajavaoct";
	String uname="root";
	String pass="admin";
	String querya="select * from register";
	String queryb="insert into register values (?,?,?,?)";
	String queryc="update register set name=?,mobile=?,desig=? where id=?";
	String queryd="delete from register where id=?";
	String querye="call spregs";
	String queryf="select * from prods";
}
