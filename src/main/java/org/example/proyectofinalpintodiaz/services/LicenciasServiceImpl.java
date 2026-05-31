package org.example.proyectofinalpintodiaz.services;

import org.example.proyectofinalpintodiaz.entities.Licencias;
import org.example.proyectofinalpintodiaz.repositories.BaseRepository;
import org.springframework.stereotype.Service;

@Service
public class LicenciasServiceImpl extends BaseServiceImpl<Licencias, Long> implements LicenciasService {
    public LicenciasServiceImpl(BaseRepository<Licencias, Long> baseRepository) {
        super(baseRepository);
    }
}
