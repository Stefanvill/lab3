package se.iths.stefan.dao;

import java.sql.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MovieDAO {
    String uri = "jdbc:mysql://stefan.villegas.se:3306/stefan";
    String dbUsername = "stefan";
    String dbPassword = "steffe05";
    Scanner scanner = new Scanner(System.in);


    public void insert() {
        boolean isRunning = true;
        while (isRunning) {
            try (Connection connection = DriverManager.getConnection(uri, dbUsername, dbPassword)) {
                String sql = "INSERT INTO as2_inventory (category, artNum,title,price,description) VALUES (?,?, ?, ?, ?)";
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                try {

                    System.out.println("""
                            1. Insert Items
                            2. Exit""");
                    int choice = scanner.nextInt();

                    switch (choice) {
                        case 1 -> {
                            System.out.println("Please put in a category");
                            String category = scanner.nextLine();
                            scanner.nextLine();

                            System.out.println("please put in Title");
                            String title = scanner.nextLine();

                            System.out.println("Please put in a price");
                            double price = scanner.nextDouble();

                            System.out.println("Please put in a Description");
                            String description = scanner.nextLine();
                            scanner.nextLine();


                            preparedStatement.setString(1, category);
                            preparedStatement.setInt(2, 0);
                            preparedStatement.setString(3, title);
                            preparedStatement.setDouble(4, price);
                            preparedStatement.setString(5, description);
                            preparedStatement.executeUpdate();
                        }
                        case 2 -> {
                            isRunning = false;
                        }
                        default -> System.out.println("Error");

                    }
                } catch (InputMismatchException e) {
                    System.out.println("Sorry have to put in the right type of values");
                    scanner.nextLine();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void readAll() {


        try (Connection connection = DriverManager.getConnection(
                uri, dbUsername, dbPassword)) {
            Statement statement = connection.createStatement();
            String sql = "SELECT * FROM as2_inventory";
            ResultSet resultSet = statement.executeQuery(sql);
            while (resultSet.next()) {
                System.out.println();
                String category = resultSet.getString("category");
                int artNum = resultSet.getInt("artNum");
                String title = resultSet.getString("title");
                double price = resultSet.getDouble("price");
                String description = resultSet.getString("description");
                StringBuilder stringBuilder = new StringBuilder("---------------------\n" +
                        "Category: " + category + "\n"
                        + "Article number: " + artNum + "\n" +
                        "title: " + title + "\n" +
                        "price: " + price + "\n" +
                        "description: " + description + "\n---------------------"
                );
                System.out.println(stringBuilder);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void update() {
        try (Connection connection = DriverManager.getConnection(uri, dbUsername, dbPassword)) {
            String sql = "UPDATE as2_inventory SET category = ?, title = ?, price = ?, description = ? WHERE artNum = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            boolean isRunning = true;
            while (isRunning) {
                try {
                    System.out.println("""
                            Please select an option
                            1. Update
                            2. Exit""");
                    int choice = scanner.nextInt();
                    scanner.nextLine();

                    switch (choice) {
                        case 1 -> {
                            System.out.println("Please put in the article number for the item you want to edit:");
                            int artnum = scanner.nextInt();
                            scanner.nextLine();

                            System.out.println("Please put in a category:");
                            String category = scanner.nextLine();

                            System.out.println("Please put in a title:");
                            String title = scanner.nextLine();

                            System.out.println("Please put in a price:");
                            double price = scanner.nextDouble();
                            scanner.nextLine();  // consume newline

                            System.out.println("Please put in a description:");
                            String description = scanner.nextLine();

                            preparedStatement.setString(1, category);
                            preparedStatement.setString(2, title);
                            preparedStatement.setDouble(3, price);
                            preparedStatement.setString(4, description);
                            preparedStatement.setInt(5, artnum);

                            int rowsUpdated = preparedStatement.executeUpdate();
                            System.out.println(rowsUpdated + " row(s) updated.");
                        }
                        case 2 -> {
                            isRunning = false;
                        }
                        default -> System.out.println("Invalid option, please enter 1 or 2.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input type, please try again.");
                    scanner.nextLine();
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
//
}
