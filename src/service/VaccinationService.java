/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Vaccination;

/**
 *
 * @author nsumba
 */
public interface VaccinationService extends Remote{
    public String vaccineRegister() throws RemoteException;
    public String vaccineUpdate() throws RemoteException;
    public String vaccineDelete() throws RemoteException;
    public List<Vaccination> getAllVaccines() throws RemoteException;
    public Vaccination getVaccinedCitizenById() throws RemoteException;
    
}
