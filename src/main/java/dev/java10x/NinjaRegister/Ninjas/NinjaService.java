package dev.java10x.NinjaRegister.Ninjas;

import org.apache.tomcat.util.json.JSONParser;
import org.hibernate.annotations.NotFound;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class NinjaService {
    private NinjaRepository ninjaRepository;

    public NinjaService(NinjaRepository ninjaRepository) {
        this.ninjaRepository = ninjaRepository;
    }

    public NinjaModel create(NinjaModel ninja) {
        return ninjaRepository.save(ninja);
    }

    public List<NinjaModel> listAllNinjas() {
        List<NinjaModel> ninjas = ninjaRepository.findAll();
         return ninjas;
    };

    public NinjaModel findNinjaById(String ninjaId) {
        Optional<NinjaModel> foundNinja = ninjaRepository.findById(UUID.fromString(ninjaId));
        return foundNinja.orElse(null);
    };

    public NinjaModel update(String ninjaId, NinjaModel updatedNinja) {
        Optional<NinjaModel> foundNinja = ninjaRepository.findById(UUID.fromString(ninjaId));

        if(ninjaRepository.existsById(foundNinja.get().getId())) {
            return ninjaRepository.save(updatedNinja);
        };

        throw new Error("Ninja not found.");
    }

    public void deleteNinjaById(String ninjaId) {
        Optional<NinjaModel> foundNinja = ninjaRepository.findById(UUID.fromString(ninjaId));

        if(foundNinja.isEmpty()) {
            throw new Error("Ninja not founded.");
        };

        ninjaRepository.delete(foundNinja.get());
    }

}
