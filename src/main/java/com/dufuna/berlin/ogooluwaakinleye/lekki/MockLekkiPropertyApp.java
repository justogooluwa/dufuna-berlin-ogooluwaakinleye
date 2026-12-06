package com.dufuna.berlin.ogooluwaakinleye.lekki;

import com.dufuna.berlin.ogooluwaakinleye.model.LekkiProperty;
import com.dufuna.berlin.ogooluwaakinleye.lekki.service.LekkiPropertyService;
import com.dufuna.berlin.ogooluwaakinleye.lekki.service.MockLekkiPropertyService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MockLekkiPropertyApp {

    public static void main(String[] args) {

        LekkiPropertyService propertyService =
                new MockLekkiPropertyService();

        // Create multiple properties
        List<LekkiProperty> properties = new ArrayList<>();


        properties.add(createProperty(
                1L,
                "Lekki Phase 1, Lagos",
                "Duplex",
                "Ogooluwa Akinleye",
                "A beautiful five bedroom duplex",
                5, 2, 1, 5, 6
        ));

        properties.add(createProperty(
                2L,
                "Victoria Island, Lagos",
                "Apartment",
                "John Doe",
                "A modern luxury apartment",
                2, 1, 1, 2, 2
        ));

        properties.add(createProperty(
                3L,
                "Ikoyi, Lagos",
                "Bungalow",
                "Jane Doe",
                "A spacious family bungalow",
                3, 2, 1, 3, 4
        ));


        // Save all properties using a for loop
        for (LekkiProperty property : properties) {
            propertyService.saveProperty(property);
        }

        System.out.println("All properties saved successfully.");

        // Retrieve one property by ID
        LekkiProperty retrievedProperty =
                propertyService.getProperty(1L);

        System.out.println("\nProperty with ID 1:");
        System.out.println(retrievedProperty);

        // Update an existing property

        LekkiProperty updatedProperty = createProperty(
                1L,
                "Lekki Phase 1, Lagos",
                "Luxury Duplex",
                "Ogooluwa Akinleye",
                "An upgraded luxury five bedroom duplex",
                5, 3, 2, 5, 6
        );

        propertyService.updateProperty(updatedProperty);

        System.out.println("\nAfter updating property ID 1:");
        System.out.println(propertyService.getProperty(1L));

        // Retrieve and display all properties
        System.out.println("\nAll Properties:");

        for (LekkiProperty property : propertyService.getProperties()) {
            System.out.println(property);
        }
    }


    private static LekkiProperty createProperty(
            Long id,
            String address,
            String type,
            String owner,
            String description,
            int bedrooms,
            int sittingRooms,
            int kitchens,
            int bathrooms,
            int toilets) {

        LekkiProperty property = new LekkiProperty();

        property.setPropertyId(id);
        property.setAddress(address);
        property.setType(type);
        property.setNumberOfBedrooms(bedrooms);
        property.setNumberOfSittingRooms(sittingRooms);
        property.setNumberOfKitchens(kitchens);
        property.setNumberOfBathrooms(bathrooms);
        property.setNumberOfToilets(toilets);
        property.setOwner(owner);
        property.setDescription(description);
        property.setValidFrom(LocalDate.of(2026, 1, 1));
        property.setValidTo(LocalDate.of(2027, 1, 1));

        return property;
    }
}
