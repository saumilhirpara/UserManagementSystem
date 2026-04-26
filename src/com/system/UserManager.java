package com.system;

import java.util.ArrayList;

public class UserManager {

    private ArrayList<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
        System.out.println("User added successfully.");
    }

    public void viewUsers() {
        for (User u : users) {
            u.displayInfo();
            u.displayRole();
            System.out.println("-------------------");
        }
    }

    public User findUserById(int id) {
        for (User u : users) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }

    public void deleteUser(int id) {
        User u = findUserById(id);
        if (u != null) {
            users.remove(u);
            System.out.println("User deleted.");
        } else {
            System.out.println("User not found.");
        }
    }

    public void updateUser(int id, String name, String email) {
        User u = findUserById(id);
        if (u != null) {
            u.setName(name);
            u.setEmail(email);
            System.out.println("User updated.");
        } else {
            System.out.println("User not found.");
        }
    }

    public ArrayList<User> getUsers() {
        return users;
    }
}