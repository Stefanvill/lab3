package se.iths.stefan.model;

import se.iths.stefan.dao.MovieDAO;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Model {
    Scanner scanner = new Scanner(System.in);
    MovieDAO movieDAO = new MovieDAO();

    public void run() {
        boolean isRunning = true;
        while (isRunning) {
            try {
                System.out.println("""
                        Please select a option!
                        1. Insert
                        2. Read
                        3. Edit
                        4. Exit
                        """);
                int choice = scanner.nextInt();
                switch (choice) {
                    case 1 -> movieDAO.insert();
                    case 2 -> movieDAO.readAll();
                    case 3 -> movieDAO.update();
                    case 4 -> isRunning = false;
                    default -> System.out.println("Error");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please put in a int");
                scanner.nextLine();
            }
        }
    }
}
//
