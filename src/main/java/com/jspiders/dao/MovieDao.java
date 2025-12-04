package com.jspiders.dao;

public interface MovieDao {
    void addMovie();
    void getMovie(Long movieId);
    void updateMovie(Long movieId);
    void deleteMovie(Long movieId);
}