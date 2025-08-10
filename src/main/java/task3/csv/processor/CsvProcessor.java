package task3.csv.processor;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import task3.csv.entity.Login;
import task3.csv.entity.Posting;

public class CsvProcessor {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public List<Login> readLogins(String filePath) throws IOException {
        List<Login> logins = new ArrayList<>();
        Path path = Paths.get(filePath);

        try (BufferedReader br = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String s = line.trim();
                if (s.startsWith("\"") && s.endsWith("\"") && s.length() >= 2) {
                    s = s.substring(1, s.length() - 1);
                }

                String[] values = s.split(",\\s*", -1);

                if (values.length < 5) {
                    System.err.println("Неполная строка (после unquote): " + s + " -> fields=" + values.length);
                    continue;
                }

                Login login = new Login();
                login.setApplication(values[0].trim());
                login.setAppAccountName(values[1].trim());
                login.setActive(Boolean.parseBoolean(values[2].trim()));
                login.setJobTitle(values[3].trim());
                login.setDepartment(values[4].trim());
                logins.add(login);
            }
        }
        return logins;
    }

    public List<Posting> readPostings(String filePath) throws IOException {
        List<Posting> postings = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] values = line.split(";", -1);
                Posting posting = new Posting();

                posting.setMatDoc(parseLong(values[0]));
                posting.setItem(parseInt(values[1]));
                posting.setDocDate(parseDate(values[2]));
                posting.setPstngDate(parseDate(values[3]));
                posting.setMaterialDescription(values[4].trim());
                posting.setQuantity(parseInt(values[5]));
                posting.setBun(values[6].trim());
                posting.setAmountLc(parseBigDecimal(values[7]));
                posting.setCurrency(values[8].trim());
                posting.setUserName(values[9].trim());

                postings.add(posting);
            }
        }
        return postings;
    }

    public void processPostingsAuthorization(List<Posting> postings, List<Login> logins) {

        Set<String> activeUsers = logins.stream()
                .filter(Login::isActive)
                .map(Login::getAppAccountName)
                .collect(Collectors.toSet());

        for (Posting posting : postings) {
            if (activeUsers.contains(posting.getUserName())) {
                posting.setAuthorizedSupply(true);
            } else {
                posting.setAuthorizedSupply(false);
            }
        }
    }

    private Long parseLong(String value) {
        try { return Long.parseLong(value.trim()); } catch (NumberFormatException e) { return null; }
    }
    private Integer parseInt(String value) {
        try { return Integer.parseInt(value.trim()); } catch (NumberFormatException e) { return null; }
    }
    private BigDecimal parseBigDecimal(String value) {
        try { return new BigDecimal(value.trim().replace(",", ".")); } catch (NumberFormatException e) { return null; }
    }
    private LocalDate parseDate(String value) {
        try { return LocalDate.parse(value.trim(), DATE_FORMATTER); } catch (DateTimeParseException e) { return null; }
    }
}
