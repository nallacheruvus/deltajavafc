package com.sa.db;

import java.awt.Font;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import com.sa.recs.Register;

public final class MyFrame extends JFrame implements DbConsts  {
	
	static Connection conn = null;
	static {
		try {
			conn = DriverManager.getConnection(conna, uname, pass);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public MyFrame() {
		var mycont=this.getContentPane();
//		JOptionPane.showMessageDialog(null, "About to view the contents of a table");
		Vector<String> vec=new Vector<String>();
		List<Register> li = new ArrayList<Register>();
		try {
			Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			ResultSet rs = st.executeQuery(querya);
			while (rs.next()) {
				var r = new Register(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4));
				vec.add(r.toString());
			}
			JComboBox<String> combo=new JComboBox<String>(vec);
			mycont.add(combo);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
