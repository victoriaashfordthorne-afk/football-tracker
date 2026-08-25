package MbemX.example.Football.app2.Dto;

import MbemX.example.Football.app2.Entity.Match;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(
        name = "MatchDTO",
        description = "Data required to schedule a football match"
)
public class MatchDto {

    @NotNull(message = "Home team is required")
    @Schema(
            description = "ID of the home team",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long homeTeamId;

    @NotNull(message = "Away team is required")
    @Schema(
            description = "ID of the away team",
            example = "2",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long teamAwayId;

    @NotNull(message = "Stadium is required")
    @Schema(
            description = "ID of the stadium where the match will be played",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long stadiumId;

    @NotNull(message = "Match date is required")
    @FutureOrPresent(message = "Match date must not be in the past")
    @Schema(
            description = "Date of the match. Must not be in the past.",
            example = "2026-09-15",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private LocalDate date;

    @NotNull(message = "Kick-off time is required")
    @Schema(
            description = "Kick-off time of the match",
            example = "15:30:00",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private LocalTime hour;

    public MatchDto(Match match) {
    }
}