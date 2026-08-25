package MbemX.example.Football.app2.Controller;



import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(
        name = "Home",
        description = "Endpoints for checking the authenticated FECAFOOT user"
)
public class HomeController {

    @Operation(
            summary = "Home page",
            description = "Returns a welcome message for the authenticated FECAFOOT user."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "User is authenticated successfully"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "User is not authenticated"
            )
    })
    @GetMapping("/")
    public String home(Authentication authentication) {

        return "Welcome to the FECAFOOT Tournament Management Tool, "
                + authentication.getName();
    }
}
