package com.hibernate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Laptop
{
    private String brand;
    private String model;
    private int ram;
    // @ManyToOne
    // @ManyToMany(mappedBy = "laptop")
    // private List<Alien> alien;
    // public Alien getAlien() {
    //     return alien;
    // }
    // public void setAlien(Alien alien) {
    //     this.alien = alien;
    // }
    @Id
    private int lid;

    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public int getRam() {
        return ram;
    }
    public void setRam(int ram) {
        this.ram = ram;
    }
    @Override
    public String toString() {
        return "Laptop [brand=" + brand + ", model=" + model + ", ram=" + ram + ", lid=" + lid + "]";
    }
    public int getLid() {
        return lid;
    }
    public void setLid(int lid) {
        this.lid = lid;
    }
    // public List<Alien> getAlien() {
    //     return alien;
    // }
    // public void setAlien(List<Alien> alien) {
    //     this.alien = alien;
    //}
}