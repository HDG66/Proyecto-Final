package org.example.proyectofinalpintodiaz.services;

import org.example.proyectofinalpintodiaz.entities.ActaDeContactacion;
import org.example.proyectofinalpintodiaz.repositories.ActaDeContactacionRepository;
import org.example.proyectofinalpintodiaz.repositories.BaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ActaDeContactacionServiceImpl extends BaseServiceImpl<ActaDeContactacion, Long> implements ActaDeContactacionService{
    @Autowired
    private ActaDeContactacionRepository actaDeContactacionRepository;

    public ActaDeContactacionServiceImpl(BaseRepository<ActaDeContactacion, Long> baseRepository) {
        super(baseRepository);
    }
}