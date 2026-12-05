package dev.java10x.NinjaRegister.Ninjas;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class NinjaController {
    private NinjaService ninjaService;

    public NinjaController(NinjaService ninjaService) {
        this.ninjaService = ninjaService;
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "Hello World!";
    };

    @PostMapping("/ninja/create")
    public NinjaModel create(@RequestBody NinjaModel ninja) {
        return ninjaService.create(ninja);
    };

    @GetMapping("/ninjas")
    public List<NinjaModel> findManyNinjas() { return ninjaService.listAllNinjas(); };

    @GetMapping("/ninja/{id}")
    public NinjaModel findNinjaById(@PathVariable String id) { return ninjaService.findNinjaById(id); };

    @PatchMapping("/ninja/:id/disable")
    public String disableNinja(String id) { return "Ninja desabilitado."; };

    @PatchMapping("/ninja/:id/enable")
    public String enableNinja(String id) { return "Ninja ativado."; };

    @PutMapping("ninja/:id")
    public String updateNinja(String id) { return "Ninja alterado com sucesso!"; };
}
