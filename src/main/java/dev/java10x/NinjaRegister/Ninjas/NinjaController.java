package dev.java10x.NinjaRegister.Ninjas;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping
public class NinjaController {
    private final NinjaService ninjaService;

    public NinjaController(NinjaService ninjaService) {
        this.ninjaService = ninjaService;
    }

    @Operation(summary = "Send a welcome message.", description = "Send a welcome message.")
    @GetMapping("/welcome")
    public String welcome() {
        return "Hello World!";
    };

    @PostMapping("/ninja/create")
    @Operation(summary = "Create a ninja.", description = "Create a new ninja and insert in the database.")
    @ApiResponse(responseCode =  "201", description = "Ninja created!")
    @ApiResponse(responseCode =  "400", description = "Ninja error creation.")
    public ResponseEntity<String> create(@RequestBody NinjaDTO ninja) {
        NinjaDTO newNinja = ninjaService.create(ninja);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Ninja " + newNinja.getName() + " created!");
    };

    @GetMapping("/ninjas")
    @Operation(summary = "List ninjas.", description = "List all ninjas on database.")
    @ApiResponse(responseCode =  "200", description = "ninjas...")
    public ResponseEntity<List<NinjaDTO>> findManyNinjas() {
        List<NinjaDTO> ninjaList = ninjaService.listAllNinjas();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ninjaList);
    };

    @GetMapping("/ninja/{id}")
    @Operation(summary = "List a ninja.", description = "List a ninja by her id.")
    @ApiResponse(responseCode =  "200")
    @ApiResponse(responseCode =  "404", description = "Ninja not found.")
    public ResponseEntity<NinjaDTO> findNinjaById(
            @Parameter(description = "Ninja id.")
            @PathVariable String id
    ) {
        NinjaDTO foundNinja = ninjaService.findNinjaById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(foundNinja);
    };

    @PatchMapping("/ninja/{id}/update")
    @Operation(summary = "Edit a ninja", description = "Update an exist ninja by her id.")
    @ApiResponse(responseCode =  "200")
    @ApiResponse(responseCode =  "404", description = "Ninja not found.")
    public NinjaDTO updateNinjaById(
            @Parameter(description = "Ninja id.")
            @PathVariable String id,

            @Parameter(description = "Ninja data.")
            @RequestBody NinjaDTO ninja
    ) {
        return ninjaService.update(id, ninja);
    }

    @PatchMapping("/ninja/{id}/disable")
    @Operation(summary = "Disable a ninja", description = "Disable an exist ninja by her id.")
    @ApiResponse(responseCode =  "200", description = "Ninja disabled as success.")
    @ApiResponse(responseCode =  "404", description = "Ninja not found.")
    public ResponseEntity<String> disableNinja(
            @Parameter(description = "Ninja id.")
            @PathVariable String id
    ) {
        if(ninjaService.findNinjaById(id) != null) {
            ninjaService.disableNinja(id);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body("Ninja disabled as success.");
        }

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Ninja with this ID not found.");
    };

    @PatchMapping("/ninja/{id}/enable")
    @Operation(summary = "Enable a ninja", description = "Enable an exist ninja by her id.")
    @ApiResponse(responseCode =  "200", description = "Ninja enabled as success.")
    @ApiResponse(responseCode =  "404", description = "Ninja not found.")
    public ResponseEntity<String> enableNinja(
            @Parameter(description = "Ninja id.")
            @PathVariable String id
    ) {
        if(ninjaService.findNinjaById(id) != null) {
            ninjaService.enableNinja(id);
            return ResponseEntity
                .status(HttpStatus.OK)
                .body("Ninja enabled as success.");
        }

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Ninja with this ID not found.");

    };

    @Operation(summary = "Delete a ninja", description = "Delete an exist ninja by her id.")
    @ApiResponse(responseCode =  "200",  description = "Ninja removed.")
    @ApiResponse(responseCode =  "404", description = "Ninja with this ID not found.")
    @DeleteMapping("ninja/{id}")
    public ResponseEntity<String> updateNinja(
            @Parameter(description = "Ninja id.")
            @PathVariable String id
    ) {
        if(ninjaService.findNinjaById(id) != null) {
            ninjaService.deleteNinjaById(id);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body("Ninja removed.");
        }

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Ninja with this ID not found.");
    };
}
