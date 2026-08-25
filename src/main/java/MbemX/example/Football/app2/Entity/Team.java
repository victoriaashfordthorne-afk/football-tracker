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

import java.time.LocalDateTime;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "teams")
@Schema(
        name = "Team",
        description = "Represents a football team participating in FECAFOOT competitions"
)
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(
            description = "Automatically generated unique team identifier",
            example = "1",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private Long id;

    @NotBlank(message = "Team name is required")
    @Size(
            min = 3,
            max = 100,
            message = "Team name must be between 3 and 100 characters"
    )
    @Column(nullable = false, unique = true, length = 100)
    @Schema(
            description = "Name of the football team",
            example = "Canon Yaoundé",
            minLength = 3,
            maxLength = 100,
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String name;

    @NotBlank(message = "Team location is required")
    @Size(
            min = 2,
            max = 100,
            message = "Team location must be between 2 and 100 characters"
    )
    @Column(nullable = false, length = 100)
    @Schema(
            description = "Location of the team's headquarters or city of origin",
            example = "Yaoundé",
            minLength = 2,
            maxLength = 100,
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String location;

    @NotNull(message = "Number of players is required")
    @Positive(message = "Number of players must be strictly positive")
    @Column(nullable = false)
    @Schema(
            description = "Number of players in the team",
            example = "25",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer effective;

    @NotBlank(message = "Team president name is required")
    @Size(
            min = 3,
            max = 100,
            message = "President name must be between 3 and 100 characters"
    )
    @Column(nullable = false, length = 100)
    @Schema(
            description = "Name of the team president",
            example = "Samuel Eto'o",
            minLength = 3,
            maxLength = 100,
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String president;

    @Column(nullable = false, updatable = false)
    @Schema(
            description = "Automatically generated date when the team was registered",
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
    private LocalDateTime lastModifiedDate;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        dateCreation = now;
        lastModifiedDate = now;
    }

    @PreUpdate
    protected void onUpdate() {
        lastModifiedDate = LocalDateTime.now();
    }
}