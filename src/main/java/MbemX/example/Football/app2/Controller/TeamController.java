package MbemX.example.Football.app2.Controller;



import MbemX.example.Football.app2.Dto.TeamDto;
import MbemX.example.Football.app2.Services.TeamServices;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
@Tag(
        name = "Team Management",
        description = "Operations for managing FECAFOOT football teams"
)
public class TeamController {

    private final TeamServices teamService;

    public TeamController(TeamServices teamService) {
        this.teamService = teamService;
    }

    @Operation(
            summary = "Create a team",
            description = "Creates a new football team."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Team successfully created",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = TeamDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid team data"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required"
            )
    })
    @PostMapping("/team/add")
      public ResponseEntity<TeamDto> creatTeam( @RequestBody TeamDto teamDto){
        TeamDto team = teamService.createTeam(teamDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(team);
    }


    @Operation(
            summary = "Get all teams",
            description = "Returns all registered football teams."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Teams successfully retrieved",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    type = "array",
                                    implementation = TeamDto.class
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required"
            )
    })
    @GetMapping("/all")
    public ResponseEntity<List<TeamDto>> findAll() {
        return ResponseEntity.ok(teamService.findAll());
    }


    @Operation(
            summary = "Get a team by ID",
            description = "Returns a specific football team using its unique identifier."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Team successfully found",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = TeamDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Team not found"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required"
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<TeamDto> findById(
            @Parameter(
                    description = "Unique identifier of the team",
                    example = "1",
                    required = true,
                    in = ParameterIn.PATH
            )
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(teamService.findById(id));
    }


    @Operation(
            summary = "Update a team",
            description = "Updates an existing football team."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Team successfully updated",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = TeamDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid team data"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Team not found"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required"
            )
    })
    @PutMapping("/{id}")
  public ResponseEntity<TeamDto> updateTeam( @PathVariable Long id,@Valid @RequestBody TeamDto teamDto){
        TeamDto team = teamService.updateTeam(id, teamDto);
        return ResponseEntity.ok(team);
    }


    @Operation(
            summary = "Delete a team",
            description = "Deletes an existing football team."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Team successfully deleted"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Team not found"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required"
            )
    })
    @DeleteMapping("/{id}")
     public ResponseEntity<Void> deleteTeam( @PathVariable Long id){
        teamService.deleteTeam(id);
        return ResponseEntity.noContent().build();
    }
}
