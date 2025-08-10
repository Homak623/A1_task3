package task3;

import java.io.*;
import java.sql.*;
import java.util.*;

import task3.csv.processor.CsvProcessor;
import task3.csv.entity.Login;
import task3.csv.entity.Posting;
import task3.csv.scripts.SaveDataToPostgres;

public class UnauthorizedDeliveries {
    static String url = "jdbc:postgresql://localhost:5432/postgres";
    static String user = "postgres";
    static String password = "postgres";

    public static void main(String[] args) {
        CsvProcessor processor = new CsvProcessor();
        SaveDataToPostgres dbSaver = new SaveDataToPostgres();

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            System.out.println("Чтение файлов...");
            List<Login> logins = processor.readLogins("logins.csv");
            List<Posting> postings = processor.readPostings("postings.csv");
            System.out.println("Прочитано " + logins.size() + " логинов и " + postings.size() + " поставок.");

            logins.stream().limit(10).forEach(l -> System.out.println("Login parsed: " + l.getAppAccountName() + " active=" + l.isActive()));

            System.out.println("Обработка поставок...");
            processor.processPostingsAuthorization(postings, logins);

            long authCount = postings.stream().filter(Posting::isAuthorizedSupply).count();
            System.out.println("Authorized postings: " + authCount + " / " + postings.size());

            System.out.println("Сохранение в PostgreSQL...");
            dbSaver.saveLogins(logins, conn);
            dbSaver.savePostings(postings, conn);
            System.out.println("Данные успешно сохранены!");

        } catch (IOException e) {
            System.err.println("Ошибка чтения файла: " + e.getMessage());
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Ошибка базы данных: " + e.getMessage());
            e.printStackTrace();
        }
    }
}