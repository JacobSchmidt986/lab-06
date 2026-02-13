package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City>{
    private String city;
    private String province;
    City(String city, String province){
        this.city = city;
        this.province = province;
    }
    /**
     * Gets the city name
     * @return name of the city
     */
    String getCityName(){
        return this.city;
    }
    /**
     * Gets the province name
     * @return name of the province
     */
    String getProvinceName(){
        return this.province;
    }
    @Override
    public int compareTo(City o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }
    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        City city = (City) o;
        return this.city.equals(city.city) && this.province.equals(city.province);
    }
    @Override
    public int hashCode() {
        return city.hashCode() + province.hashCode();
    }
}
