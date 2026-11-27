package entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table(name = "stay")
@Entity(name = "Stay")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(of = "ticket")
public class Stay {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ticket;

    private String observation;
    @Enumerated(EnumType.STRING)
    private StatusStay status;

    private LocalDateTime date_start;
    private LocalDateTime date_end;

    private BigDecimal kwhConsumed;
    private BigDecimal costParking;
    private BigDecimal costCharging;
    private BigDecimal amountPaid;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "id_vehicle")
    private Vehicle vehicle;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "id_vacancy")
    private Vacancy vacancy;

    public Stay(Long ticket, String observation, StatusStay status, LocalDateTime date_start, LocalDateTime date_end, BigDecimal kwhConsumed, BigDecimal costParking, BigDecimal costCharging, BigDecimal amountPaid, Vehicle vehicle, Vacancy vacancy) {
        this.ticket = ticket;
        this.observation = observation;
        this.status = status;
        this.date_start = date_start;
        this.date_end = date_end;
        this.kwhConsumed = kwhConsumed;
        this.costParking = costParking;
        this.costCharging = costCharging;
        this.amountPaid = amountPaid;
        this.vehicle = vehicle;
        this.vacancy = vacancy;
    }
}
