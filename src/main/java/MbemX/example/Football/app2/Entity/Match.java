package MbemX.example.Football.app2.Entity;


import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.config.YamlProcessor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "matches")
@Schema(
        name = "Match",
        description = "Represents a football match between two teams at a stadium"
)
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(
            description = "Automatically generated unique match identifier",
            example = "1"

    )
    private Long id;

    @NotNull(message = "Home team is required")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "home_team_id", nullable = false)
    @Schema(
            description = "Home team playing the match",
            example = "The Ndole Fc"

    )
    private Team homeTeam;

    @NotNull(message = "Away team is required")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "away_team_id", nullable = false)
    @Schema(
            description = "Away team playing the match",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Team teamAway;

    @NotNull(message = "Stadium is required")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "stadium_id", nullable = false)
    @Schema(
            description = "Stadium where the match will be played",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Stadium stadium;

    @NotNull(message = "Match date is required")
    @FutureOrPresent(message = "Match date must not be in the past")
    @Column(nullable = false)
    @Schema(
            description = "Date on which the match will be played. Must not be in the past.",
            example = "2026-09-15",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private LocalDate date;

    @NotNull(message = "Kick-off time is required")
    @Column(nullable = false)
    @Schema(
            description = "Kick-off time of the match",
            example = "15:30:00",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private LocalTime hour;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Schema(
            description = "Match status automatically generated when the match is created. The user does not enter this value.",
            example = "CONFIRM",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private YamlProcessor.MatchStatus status;

    @Column(nullable = false, updatable = false)
    @Schema(
            description = "Automatically generated date when the match was scheduled",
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


