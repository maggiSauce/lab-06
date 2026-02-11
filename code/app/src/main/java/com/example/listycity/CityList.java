package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city
     *      this is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return
     *      Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * This returns whether a list contains a given City
     * @param city
     * @return
     *      Returns the boolean statement if the city is in the CityList
     */
    public boolean hasCity(City city) {
        return getCities().contains(city);
    }

    /**
     * this function removes a city from the CityList if it exists and throws an exception if not
     * @param city
     */
    public void removeCity(City city) {
        if (getCities().contains(city)) {
            cities.remove(city);
        } else {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /**
     * this function returns the number of cities in the CityList
     * @return
     */
    public int countCities() {
        return cities.size();
    }
}
