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

public class Series {
    public String seriesId;
    public String seriesName;
    public String seriesAge;
    public String seriesNumberOfEpisodes;

    private static ArrayList<Series> seriesList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    // Constructor for series object
    public Series(String seriesId, String seriesName, String seriesAge, String seriesNumberOfEpisodes) {
        this.seriesId = seriesId;