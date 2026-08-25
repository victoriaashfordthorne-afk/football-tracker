package MbemX.example.Football.app2.Dto;


import MbemX.example.Football.app2.Entity.Stadium;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Schema(
        name = "StadiumDTO",
        description = "Data required to create or update a stadium"
)
public class StadiumDto {

    @NotBlank(message = "Stadium name is required")
    @Size(
            min = 3,
            max = 100,
            message = "Stadium name must be between 3 and 100 characters"
    )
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
            message = "Stadium location must be between 2 and 100 characters"
    )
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
    @Schema(
            description = "Stadium capacity in number of spectators",
            example = "50000",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer ability;

    @NotNull(message = "Parking information is required")
    @Schema(
            description = "Indicates whether the stadium has a car park",
            example = "true",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Boolean parking;

    public StadiumDto(Stadium stadium) {
    }
}