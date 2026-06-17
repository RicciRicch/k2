/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.troskoviapp.troskovi.app.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 *
 * @author ThinkPad
 */
public class AuthFilter implements Filter{

    @Override
    public void doFilter(ServletRequest sr, ServletResponse sr1, FilterChain fc) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest)sr;
        HttpServletResponse response = (HttpServletResponse)sr1;
        
        String path = request.getRequestURI().substring(request.getContextPath().length());
        
        boolean javnaPutanja = (path.equals("/login") || path.equals("/"));
        
        HttpSession session = request.getSession(false);
        boolean prijavljen = session != null && session.getAttribute("korisnik") != null;
        
        if(prijavljen && javnaPutanja){
            response.sendRedirect(request.getContextPath() + "/troskovi");
            return;
        }
        
        if(javnaPutanja || prijavljen){
            fc.doFilter(sr, sr1);
        }else{
            response.sendRedirect(request.getContextPath() + "/login");
        }
        
    }
    
}
