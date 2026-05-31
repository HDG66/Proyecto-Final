package org.example.proyectofinalpintodiaz.services;

import org.example.proyectofinalpintodiaz.entities.Ruta;
import org.example.proyectofinalpintodiaz.repositories.BaseRepository;
import org.springframework.stereotype.Service;

@Service
public class RutaServiceImpl extends BaseServiceImpl<Ruta, Long> implements RutaService {
    public RutaServiceImpl(BaseRepository<Ruta, Long> baseRepository) {
        super(baseRepository);
    }
}
