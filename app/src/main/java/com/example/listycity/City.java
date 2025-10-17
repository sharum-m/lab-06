package com.example.listycity;

import java.util.Objects;

/**
 * This class defines a City with a name and a province.
 */
public class City implements Comparable<City> {
    private String city;
    private String province;

    /**
     * Constructs a City object with the specified name and province.
     * @param city the city name
     * @param province the province name
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the city name.
     * @return the city name
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Returns the province name.
     * @return the province name
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city to another city by name.
     * @param o another city to compare
     * @return a comparison result based on alphabetical order
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    /**
     * Checks if this city is equal to another city.
     * Two cities are equal if they have the same name and province.
     * @param o the object to compare
     * @return true if the cities are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof City)) {
            return false;
        }
        City cityObj = (City) o;
        return city.equals(cityObj.city) && province.equals(cityObj.province);
    }

    /**
     * Returns the hash code for this city.
     * @return the hash code value
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}
