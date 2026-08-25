package MbemX.example.Football.app2.Controller;


import MbemX.example.Football.app2.Dto.StadiumDto;
import MbemX.example.Football.app2.Services.StadiumServices;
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
@RequestMapping("/api/stadiums")
@Tag(
        name = "Stadium Management",
        description = "Operations for managing FECAFOOT stadiums"
)
public class StadiumController {

    private final StadiumServices stadiumService;

    public StadiumController(StadiumServices stadiumService) {
        this.stadiumService = stadiumService;
    }

    @Operation(
            summary = "Create a stadium",
            description = "Creates a new stadium in the FECAFOOT system."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Stadium successfully created",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = StadiumDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid stadium data"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required"
            )
    })
@PostMapping("/add")
    public ResponseEntity<StadiumDto> createStadium(   @Valid @RequestBody StadiumDto stadiumDto){
        StadiumDto stadium = stadiumService.createStadium(stadiumDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(stadium);
    }

    @Operation(
            summary = "Get all stadiums",
            description = "Returns the list of all registered FECAFOOT stadiums."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Stadiums successfully retrieved",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    type = "array",
                                    implementation = StadiumDto.class
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required"
            )
    })
    @GetMapping("/stadium/all")
    public ResponseEntity<List<StadiumDto>> findAll() {
        return ResponseEntity.ok(stadiumService.findAll());
    }


    @Operation(
            summary = "Get a stadium by ID",
            description = "Returns a specific stadium using its unique identifier."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Stadium successfully found",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = StadiumDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Stadium not found"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required"
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<StadiumDto> findById(
            @Parameter(
                    description = "Unique identifier of the stadium",
                    example = "1",
                    required = true,
                    in = ParameterIn.PATH
            )
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(stadiumService.findById(id));
    }


    @Operation(
            summary = "Update a stadium",
            description = "Updates an existing stadium."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Stadium successfully updated",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = StadiumDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid stadium data"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Stadium not found"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required"
            )
    })
     @PutMapping("/stadium/{id}")

    public ResponseEntity<StadiumDto> updateStadium( @PathVariable Long id,  @Valid @RequestBody StadiumDto stadiumDto){
        StadiumDto stadium = stadiumService.updateStadium(id, stadiumDto);
        return ResponseEntity.ok(stadium);
    }


    @Operation(
            summary = "Delete a stadium",
            description = "Deletes an existing stadium."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Stadium successfully deleted"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Stadium not found"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required"
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStadium(@PathVariable  Long id){
        stadiumService.deleteStadium(id);
        return ResponseEntity.noContent().build();
    }

}
