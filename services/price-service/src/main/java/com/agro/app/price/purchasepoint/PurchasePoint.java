package com.agro.app.price.purchasepoint;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.proxy.HibernateProxy;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

@Entity
@Table(name = "purchase_point")
@Getter
@Setter
@NoArgsConstructor
public class PurchasePoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "purchase_point_id")
    @Setter(AccessLevel.NONE)
    private Long purchasePointId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "city", nullable = false)
    private String city;

    @Column(name = "address")
    private String address;

    @Column(name = "postal_code", length = 6)
    private String postalCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "voivodeship", nullable = false, length = 50)
    private Voivodeship voivodeship;

    @Column(name = "county", length = 100)
    private String county;

    @Column(name = "latitude", precision = 9, scale = 6)
    @Setter(AccessLevel.NONE)
    private BigDecimal latitude;

    @Column(name = "longitude", precision = 9, scale = 6)
    @Setter(AccessLevel.NONE)
    private BigDecimal longitude;

    @Column(name = "nip", length = 10)
    private String nip;

    @Column(name = "regon", length = 14)
    private String regon;

    @Column(name = "phone_number", length = 16)
    private String phoneNumber;

    @Column(name = "email", length = 254)
    private String email;

    @Column(name = "website")
    private String website;

    @Column(name = "active", nullable = false)
    private boolean active = true;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    @Setter(AccessLevel.NONE)
    private Instant updatedAt;

    public void setCoordinates(BigDecimal latitude, BigDecimal longitude) {
        if ((latitude == null) != (longitude == null)) {
            throw new IllegalArgumentException("Latitude and longitude must be set together");
        }
        this.latitude = latitude;
        this.longitude = longitude;
    }

    @Override
    public final boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || effectiveClass(this) != effectiveClass(o)) {
            return false;
        }
        PurchasePoint other = (PurchasePoint) o;
        return isActive() == other.isActive()
                && Objects.equals(getName(), other.getName())
                && Objects.equals(getCity(), other.getCity())
                && Objects.equals(getAddress(), other.getAddress())
                && Objects.equals(getPostalCode(), other.getPostalCode())
                && getVoivodeship() == other.getVoivodeship()
                && Objects.equals(getCounty(), other.getCounty())
                && sameNumber(getLatitude(), other.getLatitude())
                && sameNumber(getLongitude(), other.getLongitude())
                && Objects.equals(getNip(), other.getNip())
                && Objects.equals(getRegon(), other.getRegon())
                && Objects.equals(getPhoneNumber(), other.getPhoneNumber())
                && Objects.equals(getEmail(), other.getEmail())
                && Objects.equals(getWebsite(), other.getWebsite());
    }

    @Override
    public final int hashCode() {
        return Objects.hash(
                getName(), getCity(), getAddress(), getPostalCode(), getVoivodeship(), getCounty(),
                normalized(getLatitude()), normalized(getLongitude()),
                getNip(), getRegon(), getPhoneNumber(), getEmail(), getWebsite(), isActive());
    }

    private static boolean sameNumber(BigDecimal a, BigDecimal b) {
        return a == null ? b == null : b != null && a.compareTo(b) == 0;
    }

    private static BigDecimal normalized(BigDecimal value) {
        return value == null ? null : value.stripTrailingZeros();
    }

    private static Class<?> effectiveClass(Object o) {
        return o instanceof HibernateProxy proxy
                ? proxy.getHibernateLazyInitializer().getPersistentClass()
                : o.getClass();
    }
}
