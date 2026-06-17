/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.troskoviapp.troskovi.app.config;

import com.troskoviapp.troskovi.app.service.TrosakService;
import com.troskoviapp.troskovi.app.service.impl.TrosakServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 *
 * @author ThinkPad
 */
@Configuration
@ComponentScan({"com.troskoviapp.troskovi.app"})
public class AppConfig {
    
    
    @Bean
    public TrosakService trosakService(){
        return new TrosakServiceImpl();
    }
}
