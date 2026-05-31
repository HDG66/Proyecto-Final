package org.example.proyectofinalpintodiaz.services;

import org.example.proyectofinalpintodiaz.entities.Vehiculo;
import org.example.proyectofinalpintodiaz.repositories.BaseRepository;
import org.springframework.stereotype.Service;

@Service
public class VehiculoServiceImpl extends BaseServiceImpl<Vehiculo, Long> implements VehiculoService{
    public VehiculoServiceImpl(BaseRepository<Vehiculo, Long> baseRepository) {
        super(baseRepository);
    }
}
