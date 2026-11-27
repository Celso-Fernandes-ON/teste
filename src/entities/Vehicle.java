package entities;

import jakarta.persistence.*;
import lombok.*;


@Table(name = "vehicle")
@Entity(name = "Vehicle")
@Getter
@Setter
//@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String license_plate;

    @Enumerated(EnumType.STRING)
    private Type type;

    private String make;
    private String model;

    public Vehicle(String license_plate, Type type, String make, String model) {
        this.license_plate = license_plate;
        this.type = type;
        this.make = make;
        this.model = model;
    }
}
