package org.example.proyectofinalpintodiaz.services;

import org.example.proyectofinalpintodiaz.entities.TipoDeInfraccion;
import org.example.proyectofinalpintodiaz.repositories.BaseRepository;
import org.springframework.stereotype.Service;

@Service
public class TipoDeInfraccionServiceImpl extends BaseServiceImpl<TipoDeInfraccion, Long> implements TipoDeInfraccionService {
    public TipoDeInfraccionServiceImpl(BaseRepository<TipoDeInfraccion, Long> baseRepository) {
        super(baseRepository);
    }
}
