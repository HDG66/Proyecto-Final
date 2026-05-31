package org.example.proyectofinalpintodiaz.services;

import org.example.proyectofinalpintodiaz.entities.AutoridadDeConstatacion;
import org.example.proyectofinalpintodiaz.repositories.BaseRepository;
import org.springframework.stereotype.Service;

@Service
public class AutoridadDeConstatacionServiceImpl extends BaseServiceImpl<AutoridadDeConstatacion, Long> implements AutoridadDeConstatacionService {
    public AutoridadDeConstatacionServiceImpl(BaseRepository<AutoridadDeConstatacion, Long> baseRepository) {
        super(baseRepository);
    }
}
