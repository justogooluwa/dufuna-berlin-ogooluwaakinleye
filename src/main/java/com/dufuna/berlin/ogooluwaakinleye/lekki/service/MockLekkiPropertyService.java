package com.dufuna.berlin.ogooluwaakinleye.lekki.service;

import com.dufuna.berlin.ogooluwaakinleye.model.LekkiProperty;
import com.dufuna.berlin.ogooluwaakinleye.lekki.repository.SimpleLekkiPropertyRepository;
import com.dufuna.berlin.ogooluwaakinleye.lekki.repository.SimpleLekkiPropertyRepositoryImpl;

import java.util.List;

public class MockLekkiPropertyService implements LekkiPropertyService {

    private final SimpleLekkiPropertyRepository repository;

    public MockLekkiPropertyService() {
        this.repository = new SimpleLekkiPropertyRepositoryImpl();
    }

    public MockLekkiPropertyService(SimpleLekkiPropertyRepository repository) {
        this.repository = repository;
    }

    private void validateProperty(LekkiProperty property) {

        if (property == null) {
            throw new IllegalArgumentException("Property cannot be null");
        }

        if (property.getType() == null || property.getType().isBlank()) {
            throw new IllegalArgumentException("Type cannot be empty");
        }

        if (property.getNumberOfBedrooms() < 0) {
            throw new IllegalArgumentException("Bedrooms cannot be negative");
        }
    }

    @Override
    public LekkiProperty saveProperty(LekkiProperty property) {
        validateProperty(property);

        repository.save(property);
        return property;
    }

    @Override
    public LekkiProperty getProperty(Long propertyId) {
        return repository.findById(propertyId);
    }

    @Override
    public List<LekkiProperty> getProperties() {
        return repository.findAll();
    }

    @Override
    public void updateProperty(LekkiProperty property) {
        validateProperty(property);

        repository.update(property);
    }
}
