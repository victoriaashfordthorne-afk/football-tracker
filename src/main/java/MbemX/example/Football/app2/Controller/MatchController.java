package MbemX.example.Football.app2.Controller;


import MbemX.example.Football.app2.Dto.MatchDto;
import MbemX.example.Football.app2.Services.MatchServices;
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
@RequestMapping("/api/matches")
@Tag(
        name = "Match Management",
        description = "Operations for scheduling and managing FECAFOOT matches"
)
public class MatchController {

    private final MatchServices matchService;

    public MatchController(MatchServices matchService) {
        this.matchService = matchService;
    }

    @Operation(
            summary = "Schedule a match",
            description = "Schedules a new football match between two teams at a stadium."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Match successfully scheduled",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = MatchDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid match data"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Home team, away team, or stadium not found"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required"
            )
    })
    @PostMapping
    public ResponseEntity<MatchDto> create(
            @Valid @RequestBody MatchDto matchDto
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(matchService.create(matchDto));
    }


    @Operation(
            summary = "Get all matches",
            description = "Returns all scheduled matches."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Matches successfully retrieved",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    type = "array",
                                    implementation = MatchDto.class
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required"
            )
    })
    @GetMapping
    public ResponseEntity<List<MatchDto>> findAll() {
        return ResponseEntity.ok(matchService.findAll());
    }


    @Operation(
            summary = "Get a match by ID",
            description = "Returns a specific match using its unique identifier."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Match successfully found",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = MatchDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Match not found"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required"
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<MatchDto> findById(
            @Parameter(
                    description = "Unique identifier of the match",
                    example = "1",
                    required = true,
                    in = ParameterIn.PATH
            )
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(matchService.findById(id));
    }


    @Operation(
            summary = "Update a match",
            description = "Updates the teams, stadium, date or kick-off time of an existing match."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Match successfully updated",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = MatchDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid match data"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Match, team, or stadium not found"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required"
            )
    })
    @PutMapping("/{id}")
     public ResponseEntity<MatchDto> updateMatch(@PathVariable Long id,@Valid @RequestBody MatchDto matchDto){
        MatchDto match = matchService.updateMatch(id, matchDto);
        return ResponseEntity.ok(match);
    }


    @Operation(
            summary = "Delete a match",
            description = "Deletes a scheduled match."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Match successfully deleted"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Match not found"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required"
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {
        matchService.delete(id);
        return ResponseEntity.noContent().build();
    }
}