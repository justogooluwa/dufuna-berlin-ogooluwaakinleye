package com.dufuna.berlin.ogooluwaakinleye.lekki.service;

import com.dufuna.berlin.ogooluwaakinleye.model.LekkiProperty;
import com.dufuna.berlin.ogooluwaakinleye.lekki.repository.SimpleLekkiPropertyRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MockLekkiPropertyServiceTest {

    @Mock
    private SimpleLekkiPropertyRepository repository;

    private MockLekkiPropertyService service;

    @BeforeEach
    void setUp() {
        service = new MockLekkiPropertyService(repository);
    }

    private LekkiProperty createValidProperty() {
        LekkiProperty property = new LekkiProperty();
        property.setPropertyId(1L);
        property.setAddress("Lekki Phase 1, Lagos");
        property.setType("Duplex");
        property.setNumberOfBedrooms(4);
        property.setOwner("John Doe");

        return property;
    }

    @Test
    void shouldSaveValidProperty() {
        LekkiProperty property = createValidProperty();

        LekkiProperty result = service.saveProperty(property);

        assertSame(property, result);
        verify(repository).save(property);
    }

    @Test
    void shouldThrowExceptionWhenSavingNullProperty() {
        assertThrows(IllegalArgumentException.class,
                () -> service.saveProperty(null));

        verifyNoInteractions(repository);
    }

    @Test
    void shouldThrowExceptionWhenPropertyTypeIsEmpty() {
        LekkiProperty property = createValidProperty();
        property.setType("");

        assertThrows(IllegalArgumentException.class,
                () -> service.saveProperty(property));

        verifyNoInteractions(repository);
    }

    @Test
    void shouldThrowExceptionWhenBedroomsAreNegative() {
        LekkiProperty property = createValidProperty();
        property.setNumberOfBedrooms(-1);

        assertThrows(IllegalArgumentException.class,
                () -> service.saveProperty(property));

        verifyNoInteractions(repository);
    }

    @Test
    void shouldReturnPropertyById() {
        LekkiProperty property = createValidProperty();

        when(repository.findById(1L)).thenReturn(property);

        LekkiProperty result = service.getProperty(1L);

        assertSame(property, result);
        verify(repository).findById(1L);
    }

    @Test
    void shouldReturnAllProperties() {
        List<LekkiProperty> properties =
                List.of(createValidProperty());

        when(repository.findAll()).thenReturn(properties);

        List<LekkiProperty> result = service.getProperties();

        assertEquals(1, result.size());
        assertSame(properties, result);
        verify(repository).findAll();
    }

    @Test
    void shouldUpdateValidProperty() {
        LekkiProperty property = createValidProperty();

        service.updateProperty(property);

        verify(repository).update(property);
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNullProperty() {
        assertThrows(IllegalArgumentException.class,
                () -> service.updateProperty(null));

        verifyNoInteractions(repository);
    }
}
