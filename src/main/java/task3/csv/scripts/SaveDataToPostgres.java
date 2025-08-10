package task3.csv.scripts;

import java.sql.*;
import java.util.List;

import task3.csv.entity.Login;
import task3.csv.entity.Posting;

public class SaveDataToPostgres {

    public void saveLogins(List<Login> logins, Connection connection) throws SQLException {
        String createSQL = "CREATE TABLE IF NOT EXISTS logins (" +
                "application TEXT, " +
                "app_account_name TEXT PRIMARY KEY, " +
                "is_active BOOLEAN, " +
                "job_title TEXT, " +
                "department TEXT);";

        String insertSQL = "INSERT INTO logins (application, app_account_name, is_active, job_title, department) " +
                "VALUES (?, ?, ?, ?, ?);";

        try (Statement stmt = connection.createStatement()) {
            stmt.execute("DROP TABLE IF EXISTS logins;");
            stmt.execute(createSQL);
        }

        try (PreparedStatement pstmt = connection.prepareStatement(insertSQL)) {
            for (Login login : logins) {
                pstmt.setString(1, login.getApplication());
                pstmt.setString(2, login.getAppAccountName());
                pstmt.setBoolean(3, login.isActive());
                pstmt.setString(4, login.getJobTitle());
                pstmt.setString(5, login.getDepartment());
                pstmt.addBatch();
            }
            pstmt.executeBatch();
        }
    }

    public void savePostings(List<Posting> postings, Connection connection) throws SQLException {
        String createSQL = "CREATE TABLE IF NOT EXISTS postings (" +
                "mat_doc BIGINT, " +
                "item INT, " +
                "doc_date DATE, " +
                "pstng_date DATE, " +
                "material_description TEXT, " +
                "quantity INT, " +
                "bun TEXT, " +
                "amount_lc NUMERIC, " +
                "crcy TEXT, " +
                "user_name TEXT, " +
                "authorized_supply BOOLEAN, " +
                "PRIMARY KEY (mat_doc, item)" +
                ");";

        String insertSQL = "INSERT INTO postings (mat_doc, item, doc_date, pstng_date, material_description, " +
                "quantity, bun, amount_lc, crcy, user_name, authorized_supply) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);";

        try (Statement stmt = connection.createStatement()) {
            stmt.execute("DROP TABLE IF EXISTS postings;");
            stmt.execute(createSQL);
        }

        try (PreparedStatement pstmt = connection.prepareStatement(insertSQL)) {
            for (Posting posting : postings) {
                pstmt.setObject(1, posting.getMatDoc());
                pstmt.setObject(2, posting.getItem());
                pstmt.setObject(3, posting.getDocDate() != null ? Date.valueOf(posting.getDocDate()) : null);
                pstmt.setObject(4, posting.getPstngDate() != null ? Date.valueOf(posting.getPstngDate()) : null);
                pstmt.setString(5, posting.getMaterialDescription());
                pstmt.setObject(6, posting.getQuantity());
                pstmt.setString(7, posting.getBun());
                pstmt.setObject(8, posting.getAmountLc());
                pstmt.setString(9, posting.getCurrency());
                pstmt.setString(10, posting.getUserName());
                pstmt.setBoolean(11, posting.isAuthorizedSupply());
                pstmt.addBatch();
            }
            pstmt.executeBatch();
        }
    }
}