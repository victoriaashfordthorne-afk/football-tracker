package MbemX.example.Football.app2.Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Table(name = "stadiums")
@Schema(
        name = "Stadium",
        description = "Represents a stadium used for FECAFOOT matches"
)
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Stadium {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(
            description = "Automatically generated unique stadium identifier",
            example = "1"

    )
    private Long id;

    @NotBlank(message = "Stadium name is required")
    @Size(
            min = 3,
            max = 100,
            message = "Stadium name must be between 3 and 100 characters"
    )
    @Column(nullable = false, length = 100)
    @Schema(
            description = "Name of the stadium",
            example = "Ahmadou Ahidjo Stadium",
            minLength = 3,
            maxLength = 100,
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String name;

    @NotBlank(message = "Stadium location is required")
    @Size(
            min = 2,
            max = 100,
            message = "Location must be between 2 and 100 characters"
    )
    @Column(nullable = false, length = 100)
    @Schema(
            description = "City where the stadium is located",
            example = "Yaoundé",
            minLength = 2,
            maxLength = 100,
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String location;

    @NotNull(message = "Stadium capacity is required")
    @Positive(message = "Stadium capacity must be strictly positive")
    @Column(nullable = false)
    @Schema(
            description = "Stadium capacity in number of spectators",
            example = "50000",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer ability;

    @NotNull(message = "Parking information is required")
    @Column(nullable = false)
    @Schema(
            description = "Indicates whether the stadium has a car park",
            example = "true",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Boolean parking;

    @Column(nullable = false, updatable = false)
    @Schema(
            description = "Automatically generated date on which the stadium was registered",
            example = "2026-08-25T10:30:00",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private LocalDateTime dateCreation;

    @Column(nullable = false)
    @Schema(
            description = "Automatically generated date of the last record update",
            example = "2026-08-25T12:45:00",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private LocalDateTime lastDateModified;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        dateCreation = now;
        lastDateModified = now;
    }

    @PreUpdate
    protected void onUpdate() {
        lastDateModified = LocalDateTime.now();
    }


}
