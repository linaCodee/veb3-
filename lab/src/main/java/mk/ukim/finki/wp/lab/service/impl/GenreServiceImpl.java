package mk.ukim.finki.wp.lab.service.impl;

import mk.ukim.finki.wp.lab.model.Genre;
import mk.ukim.finki.wp.lab.model.exceptions.GenreNotFoundException;
import mk.ukim.finki.wp.lab.repository.jpa.GenreRepository;
import mk.ukim.finki.wp.lab.service.GenreService;
import org.springframework.stereotype.Service;

@Service
public class GenreServiceImpl implements GenreService {
    private final GenreRepository genreRepository;

    public GenreServiceImpl(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    @Override
    public Genre findById(Long id) {
        return genreRepository.findById(id).orElseThrow(()->new GenreNotFoundException(id));
    }
}
