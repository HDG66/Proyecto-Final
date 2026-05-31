package org.example.proyectofinalpintodiaz.services;

import org.example.proyectofinalpintodiaz.entities.Marca;
import org.example.proyectofinalpintodiaz.repositories.BaseRepository;
import org.springframework.stereotype.Service;

@Service
public class MarcaServiceImpl extends BaseServiceImpl<Marca, Long> implements MarcaService {
    public MarcaServiceImpl(BaseRepository<Marca, Long> baseRepository) {
        super(baseRepository);
    }
}
