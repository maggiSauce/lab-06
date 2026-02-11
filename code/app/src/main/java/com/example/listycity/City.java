package com.example.listycity;

/**
 * This is a class that defines a City
 */
public class City implements Comparable<City> {
    private String city;
    private String province;

    /**
     * This is the constructor for a City class
     * @param city
     * @param province
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * This returns the name of a city
     * @return
     */
    public String getCityName() {
        return city;
    }

    /**
     * This returns the province name of a city
     * @return
     */
    public String getProvinceName() {
        return province;
    }

    /**
     * This is an Overridden implementation of the compareTo method
     * @param o
     * @return
     */
    @Override
    public int compareTo(City o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }
}
