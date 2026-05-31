package org.example.proyectofinalpintodiaz.services;

import org.example.proyectofinalpintodiaz.entities.OrganizacionEstatal;
import org.example.proyectofinalpintodiaz.repositories.BaseRepository;
import org.springframework.stereotype.Service;

@Service
public class OrganizacionEstatalServiceImpl extends BaseServiceImpl<OrganizacionEstatal, Long> implements OrganizacionEstatalService {
    public OrganizacionEstatalServiceImpl(BaseRepository<OrganizacionEstatal, Long> baseRepository) {
        super(baseRepository);
    }
}
