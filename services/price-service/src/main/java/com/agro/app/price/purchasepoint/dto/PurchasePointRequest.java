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
        @NotBlank(message = "Nazwa jest wymagana")
        @Size(max = 255, message = "Nazwa moze miec najwyzej 255 znakow")
        String name,

        @NotBlank(message = "Miasto jest wymagane")
        @Size(max = 255, message = "Miasto moze miec najwyzej 255 znakow")
        String city,

        @Size(max = 255, message = "Adres moze miec najwyzej 255 znakow")
        String address,

        @Pattern(regexp = "^\\d{2}-\\d{3}$", message = "Kod pocztowy musi miec format NN-NNN, np. 00-950")
        String postalCode,

        @NotNull(message = "Wojewodztwo jest wymagane")
        Voivodeship voivodeship,

        @Size(max = 100, message = "Powiat moze miec najwyzej 100 znakow")
        String county,

        @DecimalMin(value = "-90", message = "Szerokosc geograficzna musi byc w zakresie -90..90")
        @DecimalMax(value = "90", message = "Szerokosc geograficzna musi byc w zakresie -90..90")
        @Digits(integer = 3, fraction = 6, message = "Szerokosc geograficzna moze miec najwyzej 6 miejsc po przecinku")
        BigDecimal latitude,

        @DecimalMin(value = "-180", message = "Dlugosc geograficzna musi byc w zakresie -180..180")
        @DecimalMax(value = "180", message = "Dlugosc geograficzna musi byc w zakresie -180..180")
        @Digits(integer = 3, fraction = 6, message = "Dlugosc geograficzna moze miec najwyzej 6 miejsc po przecinku")
        BigDecimal longitude,

        @Pattern(regexp = "^\\d{10}$", message = "NIP musi miec 10 cyfr, bez myslnikow")
        String nip,

        @Pattern(regexp = "^(\\d{9}|\\d{14})$", message = "REGON musi miec 9 lub 14 cyfr")
        String regon,

        @Pattern(regexp = "^\\+[1-9]\\d{6,14}$", message = "Telefon musi miec format +48123456789")
        String phoneNumber,

        @Email(message = "Niepoprawny adres e-mail")
        @Size(max = 254, message = "E-mail moze miec najwyzej 254 znaki")
        String email,

        @Pattern(regexp = "^https?://.+", message = "Strona musi zaczynac sie od http:// lub https://")
        @Size(max = 255, message = "Adres strony moze miec najwyzej 255 znakow")
        String website
) {

    @AssertTrue(message = "Szerokosc i dlugosc geograficzna podaje sie razem albo wcale")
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
