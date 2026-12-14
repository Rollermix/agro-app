package com.agro.app.price.purchasepoint.dto;

import com.agro.app.price.purchasepoint.PurchasePoint;
import com.agro.app.price.purchasepoint.Voivodeship;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record PurchasePointRequest(
        @NotBlank(message = "Name is required")
        @Size(max = 255, message = "Name must not exceed 255 characters")
        String name,

        @NotBlank(message = "City is required")
        @Size(max = 255, message = "City must not exceed 255 characters")
        String city,

        @Size(max = 255, message = "Address must not exceed 255 characters")
        String address,

        @Pattern(regexp = "^\\d{2}-\\d{3}$", message = "Postal code must have the format NN-NNN, e.g. 00-950")
        String postalCode,

        @NotNull(message = "Voivodeship is required")
        Voivodeship voivodeship,

        @Size(max = 100, message = "County must not exceed 100 characters")
        String county,

        @DecimalMin(value = "-90", message = "Latitude must be between -90 and 90")
        @DecimalMax(value = "90", message = "Latitude must be between -90 and 90")
        @Digits(integer = 3, fraction = 6, message = "Latitude must have at most 6 decimal places")
        BigDecimal latitude,

        @DecimalMin(value = "-180", message = "Longitude must be between -180 and 180")
        @DecimalMax(value = "180", message = "Longitude must be between -180 and 180")
        @Digits(integer = 3, fraction = 6, message = "Longitude must have at most 6 decimal places")
        BigDecimal longitude,

        @Pattern(regexp = "^\\d{10}$", message = "NIP must consist of 10 digits without dashes")
        String nip,

        @Pattern(regexp = "^(\\d{9}|\\d{14})$", message = "REGON must consist of 9 or 14 digits")
        String regon,

        @Pattern(regexp = "^\\+[1-9]\\d{6,14}$", message = "Phone number must have the format +48123456789")
        String phoneNumber,

        @Email(message = "Invalid email address")
        @Size(max = 254, message = "Email must not exceed 254 characters")
        String email,

        @Pattern(regexp = "^https?://.+", message = "Website must start with http:// or https://")
        @Size(max = 255, message = "Website must not exceed 255 characters")
        String website
) {

    @AssertTrue(message = "Latitude and longitude must be provided together or not at all")
    boolean isCoordinatesComplete() {
        return (latitude == null) == (longitude == null);
    }

    public PurchasePoint toPurchasePoint() {
        PurchasePoint purchasePoint = new PurchasePoint();
        purchasePoint.setName(name);
        purchasePoint.setCity(city);
        purchasePoint.setAddress(address);
        purchasePoint.setPostalCode(postalCode);
        purchasePoint.setVoivodeship(voivodeship);
        purchasePoint.setCounty(county);
        purchasePoint.setCoordinates(latitude, longitude);
        purchasePoint.setNip(nip);
        purchasePoint.setRegon(regon);
        purchasePoint.setPhoneNumber(phoneNumber);
        purchasePoint.setEmail(email);
        purchasePoint.setWebsite(website);
        return purchasePoint;
    }
}
