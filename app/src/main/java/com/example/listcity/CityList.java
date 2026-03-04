package com.example.listcity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps track of a list of city objects.
 */
public class CityList {

    /** The list of city objects. */
    private List<City> cities = new ArrayList<>();

    /**
     * Constructs an empty CityList.
     */
    public CityList() {
    }

    /**
     * This adds a city to the list if the city does not exist.
     * @param city
     *     This is a candidate city to add.
     * @throws IllegalArgumentException if the city already exists in the list.
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities.
     * @return Return the sorted list.
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Returns whether the given city belongs in the list.
     * @param city The city to check.
     * @return {@code true} if the city is in the list, {@code false} otherwise.
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Removes the given city from the list if it exists.
     * @param city The city to remove.
     * @throws IllegalArgumentException if the city is not in the list.
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.remove(city);
    }

    /**
     * Returns the number of cities in the list.
     * @return The count of cities.
     */
    public int countCities() {
        return cities.size();
    }
}
