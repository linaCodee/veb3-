package mk.ukim.finki.wp.lab.model.exceptions;

import mk.ukim.finki.wp.lab.model.Genre;

public class GenreNotFoundException extends RuntimeException{
    public GenreNotFoundException(Long id){
        super(String.format("Genre with %d id was not found",id));
    }
}
