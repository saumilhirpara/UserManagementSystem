package com.system;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserManager manager = new UserManager();

        manager.getUsers().addAll(FileHandler.loadFromFile());

        while (true) {
            System.out.println("\n1. Add User");
            System.out.println("2. View Users");
            System.out.println("3. Update User");
            System.out.println("4. Delete User");
            System.out.println("5. Evaluate User");
            System.out.println("6. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    manager.addUser(new RegularUser(id, name, email));
                    break;

                case 2:
                    manager.viewUsers();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("New Email: ");
                    String newEmail = sc.nextLine();

                    manager.updateUser(uid, newName, newEmail);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    manager.deleteUser(sc.nextInt());
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    User u = manager.findUserById(sc.nextInt());

                    if (u != null) {
                        System.out.print("Enter score: ");
                        Evaluation.evaluateUser(u, sc.nextInt());
                    } else {
                        System.out.println("User not found.");
                    }
                    break;

                case 6:
                    FileHandler.saveToFile(manager.getUsers());
                    System.out.println("Data saved. Exiting...");
                    return;
            }
        }
    }
}