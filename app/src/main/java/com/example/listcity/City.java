package com.example.listcity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {

    /** The name of the city. */
    private String city;

    /** The name of the province. */
    private String province;

    /**
     * Constructor for City.
     * @param city     The city name.
     * @param province The province name.
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the city name.
     * @return The city name.
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Returns the province name.
     * @return The province name.
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city to another city by name lexicographically.
     * @param o The other city object.
     * @return A negative integer, zero, or positive integer as this city name
     *         is less than, equal to, or greater than the other city name.
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    /**
     * Returns true if this city is equal to another object.
     * Two cities are equal if they have the same city name and province.
     * @param o The object to compare.
     * @return {@code true} if equal, {@code false} otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City other = (City) o;
        return this.city.equals(other.city) && this.province.equals(other.province);
    }

    /**
     * Returns a hash code for this city based on city name and province.
     * @return The hash code.
     */
    @Override
    public int hashCode() {
        return 31 * city.hashCode() + province.hashCode();
    }
}