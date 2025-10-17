package com.example.listycity;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class CityListTest {

    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.addCity(new City("Edmonton", "Alberta"));
        return cityList;
    }

    @Test
    public void testAddCity() {
        CityList cityList = mockCityList();
        City city = new City("Calgary", "Alberta");
        cityList.addCity(city);
        assertTrue(cityList.hasCity(city));
    }

    @Test
    public void testAddCityException() {
        CityList cityList = mockCityList();
        City city = new City("Edmonton", "Alberta");
        assertThrows(IllegalArgumentException.class, () -> cityList.addCity(city));
    }

    @Test
    public void testHasCity() {
        CityList cityList = mockCityList();
        City city = new City("Edmonton", "Alberta");
        assertTrue(cityList.hasCity(city));
    }

    @Test
    public void testDelete() {
        CityList cityList = mockCityList();
        City city = new City("Edmonton", "Alberta");
        cityList.delete(city);
        assertFalse(cityList.hasCity(city));
    }

    @Test
    public void testDeleteException() {
        CityList cityList = mockCityList();
        City city = new City("Vancouver", "BC");
        assertThrows(IllegalArgumentException.class, () -> cityList.delete(city));
    }

    @Test
    public void testCountCities() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.countCities());
    }
}
