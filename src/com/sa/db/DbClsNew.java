package com.sa.db;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.sa.recs.Prods;
import com.sa.recs.Register;

public class DbClsNew implements DbConsts {
	static Connection conn = null;
	static {
		try {
			conn = DriverManager.getConnection(conna, uname, pass);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public List<RegDetView> retView() {
		List<RegDetView> lid = new ArrayList<RegDetView>();
		try {
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery("select * from regdetview");
			while (rs.next()) {
				var rd = new RegDetView(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4),
						rs.getString(5));
				lid.add(rd);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return lid;
	}
	
	public List<Register> retRegsProc(){
		List<Register> lr=new ArrayList<Register>();
		try {
			CallableStatement cs=conn.prepareCall(querye);
			ResultSet rs=cs.executeQuery();
			while(rs.next()) {
				var reg=new Register(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4));
				lr.add(reg);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return lr;
	}
	
	public List<Prods> retProds(){
		List<Prods> lr=new ArrayList<>();
		try {
			CallableStatement cs=conn.prepareCall(queryf);
			ResultSet rs=cs.executeQuery();
			while(rs.next()) {
				var pr=new Prods(rs.getInt(1), rs.getString(2), rs.getDouble(3));
				lr.add(pr);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return lr;
	}
	
	public Double retMaxPrice() {
		Double pr=0.0;
		try {
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery("select max(price) as a from prods");
			while (rs.next()) {
				pr=rs.getDouble(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return pr;
	}
	

}
