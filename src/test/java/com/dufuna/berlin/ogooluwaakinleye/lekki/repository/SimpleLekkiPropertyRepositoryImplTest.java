package com.dufuna.berlin.ogooluwaakinleye.lekki.repository;

import com.dufuna.berlin.ogooluwaakinleye.model.LekkiProperty;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SimpleLekkiPropertyRepositoryImplTest {

    private SimpleLekkiPropertyRepositoryImpl repository;

    @BeforeEach
    void setUp() {
        repository = new SimpleLekkiPropertyRepositoryImpl();
    }

    private LekkiProperty createProperty(Long id, String type) {
        LekkiProperty property = new LekkiProperty();
        property.setPropertyId(id);
        property.setAddress("Lekki Phase 1, Lagos");
        property.setType(type);
        property.setNumberOfBedrooms(4);
        property.setOwner("John Doe");

        return property;
    }

    @Test
    void shouldSaveProperty() {
        LekkiProperty property = createProperty(1L, "Duplex");

        repository.save(property);

        assertSame(property, repository.findById(1L));
    }

    @Test
    void shouldThrowExceptionWhenSavingNullProperty() {
        assertThrows(IllegalArgumentException.class,
                () -> repository.save(null));
    }

    @Test
    void shouldThrowExceptionWhenSavingPropertyWithNullId() {
        LekkiProperty property = createProperty(null, "Duplex");

        assertThrows(IllegalArgumentException.class,
                () -> repository.save(property));
    }

    @Test
    void shouldFindPropertyById() {
        LekkiProperty property = createProperty(1L, "Duplex");
        repository.save(property);

        LekkiProperty result = repository.findById(1L);

        assertNotNull(result);
        assertEquals("Duplex", result.getType());
    }

    @Test
    void shouldReturnNullWhenPropertyDoesNotExist() {
        assertNull(repository.findById(99L));
    }

    @Test
    void shouldThrowExceptionWhenSearchingWithNullId() {
        assertThrows(IllegalArgumentException.class,
                () -> repository.findById(null));
    }

    @Test
    void shouldReturnAllProperties() {
        repository.save(createProperty(1L, "Duplex"));
        repository.save(createProperty(2L, "Bungalow"));

        List<LekkiProperty> result = repository.findAll();

        assertEquals(2, result.size());
    }

    @Test
    void shouldUpdateExistingProperty() {
        LekkiProperty property = createProperty(1L, "Duplex");
        repository.save(property);

        property.setType("Luxury Duplex");
        repository.update(property);

        assertEquals("Luxury Duplex",
                repository.findById(1L).getType());
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNullProperty() {
        assertThrows(IllegalArgumentException.class,
                () -> repository.update(null));
    }

    @Test
    void shouldThrowExceptionWhenUpdatingPropertyWithNullId() {
        LekkiProperty property = createProperty(null, "Duplex");

        assertThrows(IllegalArgumentException.class,
                () -> repository.update(property));
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistingProperty() {
        LekkiProperty property = createProperty(99L, "Duplex");

        assertThrows(IllegalArgumentException.class,
                () -> repository.update(property));
    }
}
