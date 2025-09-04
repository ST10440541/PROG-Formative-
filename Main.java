/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO T495
 */
import java.util.ArrayList;
import java.util.Scanner;

//GeeksforGeeks. ArrayList in Java.
//Available at: https://www.geeksforgeeks.org/arraylist-in-java/
//Accessed: [3 sep 2025]

public class Series {
    public String seriesId;
    public String seriesName;
    public String seriesAge;
    public String seriesNumberOfEpisodes;

    private static ArrayList<Series> seriesList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    // Programiz. Java Scanner Class Tutorial.
//Available at: https://www.programiz.com/java-programming/scanner
//Accessed: [3 sep 2025]
    
    public Series(String seriesId, String seriesName, String seriesAge, String seriesNumberOfEpisodes) {
        this.seriesId = seriesId;
        this.seriesName = seriesName;
        this.seriesAge = seriesAge;
        this.seriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }

    public static void captureSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        String age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();

            if (isValidAge(age)) {
                break;
            } else {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.println("Please re-enter the series age >>");
            }
        }

        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodes = scanner.nextLine();

        seriesList.add(new Series(id, name, age, episodes));
        System.out.println("Series processed successfully!!!");
    }

    p