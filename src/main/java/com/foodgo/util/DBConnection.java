package com.foodgo.util;

import java.sql.Connection;
import java.sql.DriverManager;

public final class DBConnection {

    private static final String URL = "jdbc:sqlserver://localhost:1433;"
            + "databaseName=FOODGO_DB;"
            + "encrypt=true;"
            + "trustServerCertificate=true";

    private static final String USER = "sa";

    // NHẬP MẬT KHẨU SQL SERVER CỦA BẠN Ở ĐÂY
    private static final String PASSWORD = "";

    private DBConnection() {
    }

    public static Connection getConnection() throws Exception {

        Class.forName(
                "com.microsoft.sqlserver.jdbc.SQLServerDriver");

        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD);
    }
}
