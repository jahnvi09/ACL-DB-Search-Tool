import java.io.*;
import java.sql.*;
import org.apache.ibatis.jdbc.ScriptRunner;
import oracle.jdbc.driver.OracleDriver;

public class Student {
    static Connection con;

    public static void main(String[] argv) {
        connectToDatabase();
        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. View table contents");
            System.out.println("2. Search by PUBLICATIONID");
            System.out.println("3. Search by one or more attributes");
            System.out.println("4. Exit");

            String input = readEntry("Choose an option: ");
            switch (input) {
                case "1": {
                    boolean viewPub = readEntry("PUBLICATIONS (Yes/No): ").equalsIgnoreCase("yes");
                    boolean viewAuth = readEntry("AUTHORS (Yes/No): ").equalsIgnoreCase("yes");

                    try {
                        if (viewPub) {
                            System.out.println("\nPUBLICATIONS:");
                            String sql = "SELECT * FROM PUBLICATIONS";
                            PreparedStatement pstmt = con.prepareStatement(sql);
                            ResultSet rset = pstmt.executeQuery();
                            ResultSetMetaData meta = rset.getMetaData();
                            int colCount = meta.getColumnCount();
                          
                            for (int i = 1; i <= colCount; i++) {
                                System.out.print(meta.getColumnName(i) + "\t");
                            }
                            System.out.println();
                       
                            while (rset.next()) {
                                for (int i = 1; i <= colCount; i++) {
                                    System.out.print(rset.getString(i) + "\t");
                                }
                                System.out.println();
                            }
                            rset.close();
                            pstmt.close();
                        }
                        if (viewAuth) {
                            System.out.println("\nAUTHORS:");
                            String sql = "SELECT * FROM AUTHORS";
                            PreparedStatement pstmt = con.prepareStatement(sql);
                            ResultSet rset = pstmt.executeQuery();
                            ResultSetMetaData meta = rset.getMetaData();
                            int colCount = meta.getColumnCount();
                           
                            for (int i = 1; i <= colCount; i++) {
                                System.out.print(meta.getColumnName(i) + "\t");
                            }
                            System.out.println();
                         
                            while (rset.next()) {
                                for (int i = 1; i <= colCount; i++) {
                                    System.out.print(rset.getString(i) + "\t");
                                }
                                System.out.println();
                            }
                            rset.close();
                            pstmt.close();
                        }
                    } catch (SQLException e) {
                        System.out.println("Error viewing tables: " + e.getMessage());
                    }
                    break;
                }
                case "2": {
                    String pubId = readEntry("Enter PUBLICATIONID: ");
                    try {
                        String sql = "SELECT * FROM PUBLICATIONS WHERE PUBLICATIONID = ?";
                        PreparedStatement pstmt = con.prepareStatement(sql);
                        pstmt.setString(1, pubId);
                        ResultSet rset = pstmt.executeQuery();
                        ResultSetMetaData meta = rset.getMetaData();
                        int colCount = meta.getColumnCount();
                      
                        for (int i = 1; i <= colCount; i++) {
                            System.out.print(meta.getColumnName(i) + "\t");
                        }
                        System.out.println();
                   
                        while (rset.next()) {
                            for (int i = 1; i <= colCount; i++) {
                                System.out.print(rset.getString(i) + "\t");
                            }
                            System.out.println();
                        }
                        rset.close();
                        pstmt.close();
                    } catch (SQLException e) {
                        System.out.println("Search error: " + e.getMessage());
                    }
                    break;
                }
                case "3": {
                    // Input fields
                    String author = readEntry("AUTHOR: ");
                    String title = readEntry("TITLE: ");
                    String year = readEntry("YEAR: ");
                    String type = readEntry("TYPE: ");
                
                    // Output fields
                    boolean outPubId = readEntry("PUBLICATIONID (Yes/No): ").equalsIgnoreCase("yes");
                    boolean outAuthor = readEntry("AUTHOR (Yes/No): ").equalsIgnoreCase("yes");
                    boolean outTitle = readEntry("TITLE (Yes/No): ").equalsIgnoreCase("yes");
                    boolean outYear = readEntry("YEAR (Yes/No): ").equalsIgnoreCase("yes");
                    boolean outType = readEntry("TYPE (Yes/No): ").equalsIgnoreCase("yes");
                    boolean outSummary = readEntry("SUMMARY (Yes/No): ").equalsIgnoreCase("yes");
                
                    String sortField = readEntry("Sorted by: ").toUpperCase();
                
                    // Build SELECT clause
                    StringBuilder selectClause = new StringBuilder("SELECT ");
                    boolean first = true;
                    if (outPubId) { selectClause.append("PUBLICATIONID"); first = false; }
                    if (outAuthor) { if (!first) selectClause.append(", "); selectClause.append("AUTHOR"); first = false; }
                    if (outTitle) { if (!first) selectClause.append(", "); selectClause.append("TITLE"); first = false; }
                    if (outYear) { if (!first) selectClause.append(", "); selectClause.append("YEAR"); first = false; }
                    if (outType) { if (!first) selectClause.append(", "); selectClause.append("TYPE"); first = false; }
                    if (outSummary) { if (!first) selectClause.append(", "); selectClause.append("SUMMARY"); first = false; }
                    if (first) { selectClause.append("*"); }
                    selectClause.append(" FROM PUBLICATIONS");
                
                    // Build WHERE clause
                    StringBuilder whereClause = new StringBuilder();
                    if (!author.isEmpty()) whereClause.append(" AUTHOR = ? AND");
                    if (!title.isEmpty()) whereClause.append(" TITLE = ? AND");
                    if (!year.isEmpty()) whereClause.append(" YEAR = ? AND");
                    if (!type.isEmpty()) whereClause.append(" TYPE = ? AND");
                    if (whereClause.length() > 0) {
                        whereClause.insert(0, " WHERE");
                        whereClause.setLength(whereClause.length() - 4);
                    }
                
                    // Build ORDER BY clause
                    String orderByClause = "";
                    if (!sortField.isEmpty()) {
                        if ((sortField.equals("PUBLICATIONID") && outPubId) ||
                            (sortField.equals("AUTHOR") && outAuthor) ||
                            (sortField.equals("TITLE") && outTitle) ||
                            (sortField.equals("YEAR") && outYear) ||
                            (sortField.equals("TYPE") && outType) ||
                            (sortField.equals("SUMMARY") && outSummary)) {
                            orderByClause = " ORDER BY " + sortField;
                        }
                    }
                
                    String sql = selectClause.toString() + whereClause.toString() + orderByClause;
                
                    try {
                        PreparedStatement pstmt = con.prepareStatement(sql);
                        int idx = 1;
                        if (!author.isEmpty()) pstmt.setString(idx++, author);
                        if (!title.isEmpty()) pstmt.setString(idx++, title);
                        if (!year.isEmpty()) pstmt.setInt(idx++, Integer.parseInt(year)); // Use getInt/setInt for YEAR
                        if (!type.isEmpty()) pstmt.setString(idx++, type);
                
                        ResultSet rset = pstmt.executeQuery();
                        ResultSetMetaData meta = rset.getMetaData();
                        int colCount = meta.getColumnCount();
                
                        
                        for (int i = 1; i <= colCount; i++) {
                            System.out.print(meta.getColumnName(i) + " ");
                        }
                        System.out.println();
                
                       
                        while (rset.next()) {
                            for (int i = 1; i <= colCount; i++) {
                                int typeCode = meta.getColumnType(i);
                                switch (typeCode) {
                                    case Types.INTEGER:
                                        System.out.print(rset.getInt(i) + " ");
                                        break;
                                    case Types.FLOAT:
                                    case Types.DOUBLE:
                                    case Types.REAL:
                                        System.out.print(rset.getFloat(i) + " ");
                                        break;
                                    default:
                                        System.out.print(rset.getString(i) + " ");
                                }
                            }
                            System.out.println();
                        }
                        rset.close();
                        pstmt.close();
                    } catch (SQLException e) {
                        System.out.println("Search error: " + e.getMessage());
                    }
                    break;
                }
                
                case "4":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }

    public static void connectToDatabase() {
        String jdbcUrl = "jdbc:oracle:thin:@artemis.vsnet.gmu.edu:1521/vse18c.vsnet.gmu.edu";
        String user = readEntry("Enter username: ");
        String password = readEntry("Enter password: ");

        try {
            DriverManager.registerDriver(new OracleDriver());
        } catch (SQLException e) {
            System.out.println("Failed to load JDBC/ODBC driver.");
            return;
        }

        try {
            con = DriverManager.getConnection(jdbcUrl, user, password);
            System.out.println("Connected.");

            String scriptPath = readEntry("Enter the path of the SQL script file (e.g., paper.sql): ");
            executeSQLFromFile(scriptPath);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void executeSQLFromFile(String fileName) {
        try (Reader reader = new FileReader(fileName)) {
            ScriptRunner runner = new ScriptRunner(con);
            runner.setAutoCommit(true);
            runner.setStopOnError(true);

            System.out.println("Executing SQL script: " + fileName);
            runner.runScript(reader);
            System.out.println("SQL script executed successfully.");

        } catch (IOException e) {
            System.out.println("Error reading SQL script: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static String readEntry(String prompt) {
        System.out.print(prompt);
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            return reader.readLine();
        } catch (IOException e) {
            return "";
        }
    }
}
