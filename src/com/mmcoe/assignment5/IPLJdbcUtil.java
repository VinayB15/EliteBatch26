package com.mmcoe.assignment5;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public final class IPLJdbcUtil {
	private IPLJdbcUtil() {}

	public static Connection getConnection() throws SQLException {
		Properties prop = new Properties();
		try {
			prop.load(new FileReader("src/mysql.info"));
			Class.forName(prop.getProperty("driver"));
			return DriverManager.getConnection(
				prop.getProperty("url"),
				prop.getProperty("user"),
				prop.getProperty("pass")
			);
		} catch (ClassNotFoundException | IOException e) {
			throw new SQLException(e.getMessage());
		}
	}
}
