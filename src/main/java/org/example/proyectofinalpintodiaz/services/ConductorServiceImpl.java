package org.example.proyectofinalpintodiaz.services;

import org.example.proyectofinalpintodiaz.entities.Conductor;
import org.example.proyectofinalpintodiaz.repositories.BaseRepository;
import org.springframework.stereotype.Service;

@Service
public class ConductorServiceImpl extends BaseServiceImpl<Conductor, Long> implements ConductorService {
    public ConductorServiceImpl(BaseRepository<Conductor, Long> baseRepository) {
        super(baseRepository);
    }
}