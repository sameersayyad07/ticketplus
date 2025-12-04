package com.jspiders.dao;

import com.jspiders.config.DBConfig;
import org.hibernate.Session;

public class MovieDaoImpl implements MovieDao{
    public void addMovie(){
        System.out.println("Adding Movie");
        Session session = DBConfig.getSession();
        //logics
        session.close();
    }

    public void getMovie(Long movieId){
        System.out.println("Finding Movie by id:"+movieId);
        Session session = DBConfig.getSession();
        //logics
        session.close();
    }

    public void updateMovie(Long movieId){
        System.out.println("Update Movie by id: "+movieId);
        Session session = DBConfig.getSession();
        //logics
        session.close();
    }

    public void deleteMovie(Long movieId){
        System.out.println("delete Movie by id: "+movieId);
        Session session = DBConfig.getSession();
        //logics
        session.close();
    }
}