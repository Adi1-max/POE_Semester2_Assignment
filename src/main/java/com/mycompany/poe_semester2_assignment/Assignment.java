/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poe_semester2_assignment;

/**
 *
 * @author RC_Student_lab
 */


import java.util.ArrayList;
import java.util.Scanner;

// Parent class 
class SeriesModel {
    public String seriesId;
    public String seriesName;
    public int seriesAge;
    public int numberOfEpisodes;

    public SeriesModel(String id, String name, int age, int episodes) {
        this.seriesId = id;
        this.seriesName = name;
        this.seriesAge = age;
        this.numberOfEpisodes = episodes;
    }

    // Getters and Setters (information hiding)
    public String getSeriesId() { return seriesId; }
    public String getSeriesName() { return seriesName; }
    public int getSeriesAge() { return seriesAge; }
    public int getNumberOfEpisodes() { return numberOfEpisodes; }

    public void setSeriesAge(int age) { this.seriesAge = age; }

    public void display() {
        System.out.println("----------------------------------");
        System.out.println("Series ID: " + seriesId);
        System.out.println("Name: " + seriesName);
        System.out.println("Age Restriction: " + seriesAge + "+");
        System.out.println("Episodes: " + numberOfEpisodes);
        System.out.println("----------------------------------");
    }
}

// sub class (makes us of inheritance between parent class and subclass)
class TVSeries extends SeriesModel {
    private final String genre;

    public TVSeries(String id, String name, int age, int episodes, String genre) {
        super(id, name, age, episodes);
        this.genre = genre;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Genre: " + genre);
        System.out.println("----------------------------------");
    }
}

// Main program/process
public class Assignment {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<SeriesModel> seriesList = new ArrayList<>();

    public static void main(String[] args) {
        int choice;
        System.out.println("WELCOME TO THE SERIES MANAGER");

        do {
            System.out.println("\nMENU");
            System.out.println("1. Add a new series");
            System.out.println("2. Search for a series");
            System.out.println("3. Update age restriction");
            System.out.println("4. Delete a series");
            System.out.println("5. Print all series (Report)");
            System.out.println("6. Run Unit Tests");
            System.out.println("7. Exit");
            choice = readInt("Enter your choice:");

            switch (choice) {
                case 1 -> addSeries();
                case 2 -> searchSeries();
                case 3 -> updateAge();
                case 4 -> deleteSeries();
                case 5 -> printReport();
                case 6 -> runUnitTests();
                case 7 -> System.out.println("Exiting program...");
                default -> System.out.println("Invalid option. Try again.");
            }
        } while (choice != 7);
    }

    //   Add a new series 
    static void addSeries() {
        System.out.println("\n--- Add a New Series ---");
        String id = readString("Enter series ID:");
        String name = readString("Enter series name:");

        int age;
        while (true) {
            age = readInt("Enter age restriction (2–18):");
            if (age >= 2 && age <= 18) break;
            System.out.println("Invalid age! Please try again.");
        }

        int episodes = readInt("Enter number of episodes:");
        String genre = readString("Enter genre:");
        SeriesModel s = new TVSeries(id, name, age, episodes, genre);
        seriesList.add(s);
        System.out.println("Series added successfully.");
    }

    //   Search series 
    static void searchSeries() {
        System.out.println("\n--- Search Series ---");
        String id = readString("Enter series ID to search:");
        SeriesModel s = findById(id);
        if (s != null) {
            System.out.println("Series found:");
            s.display();
        } else {
            System.out.println("No series found with ID " + id);
        }
    }

    //   Update series age 
    static void updateAge() {
        System.out.println("\n--- Update Age Restriction ---");
        String id = readString("Enter series ID to update:");
        SeriesModel s = findById(id);
        if (s != null) {
            int newAge;
            while (true) {
                newAge = readInt("Enter new age restriction (2–18):");
                if (newAge >= 2 && newAge <= 18) break;
                System.out.println("Invalid age! Please try again.");
            }
            s.setSeriesAge(newAge);
            System.out.println("Age restriction updated successfully.");
        } else {
            System.out.println("No series found with ID " + id);
        }
    }

    // Delete series 
    static void deleteSeries() {
        System.out.println("\n--- Delete Series ---");
        String id = readString("Enter series ID to delete:");
        SeriesModel s = findById(id);
        if (s != null) {
            String confirm = readString("Are you sure you want to delete this series? (y/n):");
            if (confirm.equalsIgnoreCase("y")) {
                seriesList.remove(s);
                System.out.println("Series deleted.");
            } else {
                System.out.println("Deletion cancelled.");
            }
        } else {
            System.out.println("No series found with ID " + id);
        }
    }

    //  5. Print report 
    static void printReport() {
        System.out.println("\n--- SERIES REPORT ---");
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
        } else {
            for (SeriesModel s : seriesList) {
                s.display();
            }
        }
    }

    // Helpers 
    static SeriesModel findById(String id) {
        for (SeriesModel s : seriesList) {
            if (s.getSeriesId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    static String readString(String msg) {
        System.out.print(msg + " ");
        return sc.nextLine().trim();
    }

    static int readInt(String msg) {
        while (true) {
            try {
                System.out.print(msg + " ");
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    //  section B test unit
    static void runUnitTests() {
        System.out.println("\n--- RUNNING UNIT TESTS ---");

        // Setup: Add a sample series
        SeriesModel testSeries = new TVSeries("T001", "Test Show", 13, 10, "Drama");
        seriesList.add(testSeries);

        // TestSearchSeries
        System.out.println("TestSearchSeries: " + (findById("T001") != null ? "PASSED" : "FAILED"));

        // TestSearchSeries_SeriesNotFound
        System.out.println("TestSearchSeries_SeriesNotFound: " + (findById("X999") == null ? "PASSED" : "FAILED"));

        // TestUpdateSeries
        testSeries.setSeriesAge(15);
        System.out.println("TestUpdateSeries: " + (testSeries.getSeriesAge() == 15 ? "PASSED" : "FAILED"));

        // TestDeleteSeries
        seriesList.remove(testSeries);
        System.out.println("TestDeleteSeries: " + (findById("T001") == null ? "PASSED" : "FAILED"));

        // TestDeleteSeries_SeriesNotFound
        System.out.println("TestDeleteSeries_SeriesNotFound: " + (findById("ABC") == null ? "PASSED" : "FAILED"));

        // TestSeriesAgeRestriction_AgeValid
        SeriesModel s1 = new TVSeries("T002", "AgeValid Show", 10, 8, "Comedy");
        System.out.println("TestSeriesAgeRestriction_AgeValid: " + ((s1.getSeriesAge() >= 2 && s1.getSeriesAge() <= 18) ? "PASSED" : "FAILED"));

        // TestSeriesAgeRestriction_SeriesAgeInvalid
        SeriesModel s2 = new TVSeries("T003", "AgeInvalid Show", 25, 5, "Horror");
        System.out.println("TestSeriesAgeRestriction_SeriesAgeInvalid: " + ((s2.getSeriesAge() < 2 || s2.getSeriesAge() > 18) ? "PASSED" : "FAILED"));
    }
}
