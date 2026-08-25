package MbemX.example.Football.app2.Dto;

import MbemX.example.Football.app2.Entity.Team;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(
        name = "TeamDTO",
        description = "Data required to create or update a football team"
)
public class TeamDto {

    @NotBlank(message = "Team name is required")
    @Size(
            min = 3,
            max = 100,
            message = "Team name must be between 3 and 100 characters"
    )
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
    @Schema(
            description = "Headquarters or city of origin of the team",
            example = "Yaoundé",
            minLength = 2,
            maxLength = 100,
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String location;

    @NotNull(message = "Number of players is required")
    @Positive(message = "Number of players must be strictly positive")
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
    @Schema(
            description = "Name of the team president",
            example = "Samuel Eto'o",
            minLength = 3,
            maxLength = 100,
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String president;

    public TeamDto(Team team) {
    }
}