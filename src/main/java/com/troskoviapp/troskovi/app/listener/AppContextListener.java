/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/ServletListener.java to edit this template
 */
package com.troskoviapp.troskovi.app.listener;

import com.troskoviapp.troskovi.app.config.AppConfig;
import com.troskoviapp.troskovi.app.domain.Korisnik;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Web application lifecycle listener.
 *
 * @author ThinkPad
 */
public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext ctx = sce.getServletContext();
        
        List<Korisnik> allowedUsers = new ArrayList<>();
        allowedUsers.add(new Korisnik("marko","marko123"));
        allowedUsers.add(new Korisnik("ana","ana123"));
        allowedUsers.add(new Korisnik("petar","petar123"));
        allowedUsers.add(new Korisnik("jovana","jovana123"));
        
        Set<String> onlineUsers = new HashSet<>();
        
        Set<String> everLoggedIn = new HashSet<>();
        
        ctx.setAttribute("allowedUsers", allowedUsers);
        ctx.setAttribute("onlineUsers", onlineUsers);
        ctx.setAttribute("everLoggedIn", everLoggedIn);
        
        ApplicationContext springContext = new AnnotationConfigApplicationContext(AppConfig.class);
        ctx.setAttribute("springContext", springContext);
        
        ctx.log(">>> APP POKRENUT: korisnici i Spring su spremni");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
    }
}
