package com.sa.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.sa.recs.Register;

public sealed class DbHelper implements DbConsts permits  MnClsATesterDb {
	static Connection conn = null;
	static {
		try {
			conn = DriverManager.getConnection(conna, uname, pass);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public List<Register> retRegs() {
		List<Register> li = new ArrayList<Register>();
		try {
			Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			ResultSet rs = st.executeQuery(querya);
			while (rs.next()) {
				var r = new Register(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4));
				li.add(r);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return li;
	}

	public boolean insRec(Register r) {
		boolean status = false;
		var a = r.id();
		var b = r.name();
		var c = r.mobile();
		var d = r.desig();
		try {
			PreparedStatement ps = conn.prepareStatement(queryb);
			ps.setInt(1, a);
			ps.setString(2, b);
			ps.setString(3, c);
			ps.setString(4, d);
			ps.execute();
			status = true;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return status;
	}

	public boolean upRec(Register r) {
		boolean status = false;
		var a = r.id();
		var b = r.name();
		var c = r.mobile();
		var d = r.desig();
		try {
			PreparedStatement ps = conn.prepareStatement(queryc);
			ps.setString(1, b);
			ps.setString(2, c);
			ps.setString(3, d);
			ps.setInt(4, a);
			ps.executeUpdate();
			status = true;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return status;
	}

	public boolean delRec(int id) {
		boolean status = false;
		var a = id;
		try {
			PreparedStatement ps = conn.prepareStatement(queryd);
			ps.setInt(1, a);
			ps.executeUpdate();
			status = true;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return status;
	}
}
