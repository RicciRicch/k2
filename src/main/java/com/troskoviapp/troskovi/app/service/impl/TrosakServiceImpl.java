/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.troskoviapp.troskovi.app.service.impl;

import com.troskoviapp.troskovi.app.domain.Trosak;
import com.troskoviapp.troskovi.app.service.TrosakService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author ThinkPad
 */
public class TrosakServiceImpl implements TrosakService{

    private Map<String,List<Trosak>> troskoviPoKorisniku = new HashMap<>();
    private Long counterId = 0L;
    
    private List<Trosak> listaZaKorisnika(String username){
        if(!troskoviPoKorisniku.containsKey(username)){
            troskoviPoKorisniku.put(username, new ArrayList<>());
        }
        return troskoviPoKorisniku.get(username);
    }
    
    @Override
    public List<Trosak> getTroskovi(String username) {
        return listaZaKorisnika(username);
    }

    @Override
    public Trosak getTrosak(String username, Long id) {
        for(Trosak t:listaZaKorisnika(username)){
            if(t.getId().equals(id)){
                return t;
            }
        }
        return null;
    }

    @Override
    public void addTrosak(String username, String naziv, double iznos) {
        Trosak t = new Trosak(++counterId, naziv, iznos);
        listaZaKorisnika(username).add(t);
    }

    @Override
    public void deleteTrosak(String username, Long id) {
        listaZaKorisnika(username).removeIf(t -> t.getId().equals(id));
    }

    @Override
    public void toggleStatus(String username, Long id) {
        Trosak t = getTrosak(username, id);
        if(t!=null){
            if(t.isPlaniran()){
                t.setStatus("realizovan");
            }
            else{
                t.setStatus("planiran");
            }
        }
    }

    @Override
    public double ukupnoRealizovano(String username) {
        double ukupno = 0;
        for(Trosak t: listaZaKorisnika(username)){
            if(!t.isPlaniran()){
                ukupno += t.getIznos();
            }
        }
        return ukupno;
    }
    
}
