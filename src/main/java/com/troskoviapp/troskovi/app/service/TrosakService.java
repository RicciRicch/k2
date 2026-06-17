/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.troskoviapp.troskovi.app.service;

import com.troskoviapp.troskovi.app.domain.Trosak;
import java.util.List;

/**
 *
 * @author ThinkPad
 */
public interface TrosakService {
    List<Trosak> getTroskovi(String username);
    Trosak getTrosak(String username,Long id);
    void addTrosak(String username,String naziv,double iznos);
    void deleteTrosak(String username,Long id);
    void toggleStatus(String username,Long id);
    double ukupnoRealizovano(String username);
}
