package com.hibernate;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
// @Table(name = "alien_table")
public class Alien {
    @Id
    private int aid;
    // @Column(name ="alien_name")
    private String aname;
    // @Transient
    private String tech;
    // @OneToMany(mappedBy = "alien")
    @OneToMany(fetch = FetchType.EAGER)
    private List<Laptop> laptop;

    public int getAid() {
        return aid;
    }
    @Override
    public String toString() {
        return "Alien [aid=" + aid + ", aname=" + aname + ", tech=" + tech + "]";
    }
    public void setAid(int aid) {
        this.aid = aid;
    }
    public String getAname() {
        return aname;
    }
    public void setAname(String aname) {
        this.aname = aname;
    }
    public String getTech() {
        return tech;
    }
    public void setTech(String tech) {
        this.tech = tech;
    }
    public void setLaptop(List<Laptop> laps){
        laptop = laps;
    }
    public List<Laptop> getLaptop(){
        return laptop;
    }

}
