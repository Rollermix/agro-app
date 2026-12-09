package com.agro.app.price.purchasepoint;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.text.Normalizer;
import java.util.Locale;

public enum Voivodeship {
    DOLNOSLASKIE("dolnośląskie"),
    KUJAWSKO_POMORSKIE("kujawsko-pomorskie"),
    LUBELSKIE("lubelskie"),
    LUBUSKIE("lubuskie"),
    LODZKIE("łódzkie"),
    MALOPOLSKIE("małopolskie"),
    MAZOWIECKIE("mazowieckie"),
    OPOLSKIE("opolskie"),
    PODKARPACKIE("podkarpackie"),
    PODLASKIE("podlaskie"),
    POMORSKIE("pomorskie"),
    SLASKIE("śląskie"),
    SWIETOKRZYSKIE("świętokrzyskie"),
    WARMINSKO_MAZURSKIE("warmińsko-mazurskie"),
    WIELKOPOLSKIE("wielkopolskie"),
    ZACHODNIOPOMORSKIE("zachodniopomorskie");

    private final String displayName;

    Voivodeship(String displayName) {
        this.displayName = displayName;
    }

    @JsonValue
    public String getDisplayName() {
        return displayName;
    }


    @JsonCreator
    public static Voivodeship from(String value) {
        if (value == null) {
            return null;
        }
        String normalized = normalize(value);
        for (Voivodeship voivodeship : values()) {
            if (voivodeship.name().equals(normalized)) {
                return voivodeship;
            }
        }
        throw new IllegalArgumentException("Unknown voivodeship: " + value);
    }

    private static String normalize(String value) {
        String withoutDiacritics = Normalizer.normalize(value.strip(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .replace('ł', 'l')
                .replace('Ł', 'L');
        return withoutDiacritics.replaceAll("[\\s-]+", "_").toUpperCase(Locale.ROOT);
    }
}
