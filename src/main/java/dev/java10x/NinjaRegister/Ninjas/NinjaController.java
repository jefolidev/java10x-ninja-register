package dev.java10x.NinjaRegister.Ninjas;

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

    @GetMapping("/welcome")
    public String welcome() {
        return "Hello World!";
    };

    @PostMapping("/ninja/create")
    public ResponseEntity<String> create(@RequestBody NinjaDTO ninja) {
        NinjaDTO newNinja = ninjaService.create(ninja);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Ninja " + newNinja.getName() + " created!");
    };

    @GetMapping("/ninjas")
    public ResponseEntity<List<NinjaDTO>> findManyNinjas() {
        List<NinjaDTO> ninjaList = ninjaService.listAllNinjas();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ninjaList);
    };

    @GetMapping("/ninja/{id}")
    public ResponseEntity<NinjaDTO> findNinjaById(@PathVariable String id) {
        NinjaDTO foundNinja = ninjaService.findNinjaById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(foundNinja);
    };

    @PatchMapping("/ninja/{id}/update")
    public NinjaDTO updateNinjaById(@PathVariable String id, @RequestBody NinjaDTO ninja) {
        return ninjaService.update(id, ninja);
    }

    @PatchMapping("/ninja/{id}/disable")
    public ResponseEntity<String> disableNinja(@PathVariable String id) {
        ninjaService.disableNinja(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Ninja disabled as success.");
    };

    @PatchMapping("/ninja/{id}/enable")
    public ResponseEntity<String> enableNinja(@PathVariable String id) {
        ninjaService.enableNinja(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Ninja enabled as success.");
    };

    @DeleteMapping("ninja/{id}")
    public ResponseEntity<String> updateNinja(@PathVariable String id) {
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
