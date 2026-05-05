/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.util.Date;

/**
 *
 * @author nsumba
 */
public class Vaccination {
    private String vaccination_brand;
    private Date vaccination_date;
    private Citizen citizen;

    public Vaccination() {
    }

    public Vaccination(String vaccination_brand, Date vaccination_date, Citizen citizen) {
        this.vaccination_brand = vaccination_brand;
        this.vaccination_date = vaccination_date;
        this.citizen = citizen;
    }

    public String getVaccination_brand() {
        return vaccination_brand;
    }

    public void setVaccination_brand(String vaccination_brand) {
        this.vaccination_brand = vaccination_brand;
    }

    public Date getVaccination_date() {
        return vaccination_date;
    }

    public void setVaccination_date(Date vaccination_date) {
        this.vaccination_date = vaccination_date;
    }

    public Citizen getCitizen() {
        return citizen;
    }

    public void setCitizen(Citizen citizen) {
        this.citizen = citizen;
    }
    
    
    
}
