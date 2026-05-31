package org.example.proyectofinalpintodiaz.services;

import org.example.proyectofinalpintodiaz.entities.Infraccion;
import org.example.proyectofinalpintodiaz.repositories.BaseRepository;
import org.springframework.stereotype.Service;

@Service
public class InfraccionServiceImpl extends BaseServiceImpl<Infraccion, Long> implements InfraccionService {
    public InfraccionServiceImpl(BaseRepository<Infraccion, Long> baseRepository) {
        super(baseRepository);
    }
}
