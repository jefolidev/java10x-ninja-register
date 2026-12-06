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
    private NinjaMapper ninjaMapper;

    public NinjaService(NinjaRepository ninjaRepository, NinjaMapper ninjaMapper) {
        this.ninjaRepository = ninjaRepository;
        this.ninjaMapper = ninjaMapper;
    }

    public NinjaDTO create(NinjaDTO rawNinja) {
        NinjaModel ninja = ninjaRepository.save(ninjaMapper.toModel(rawNinja));;

        return ninjaMapper.toDTO(ninja);
    }

    public List<NinjaModel> listAllNinjas() {
        List<NinjaModel> ninjas = ninjaRepository.findAll();
         return ninjas;
    };

    public NinjaModel findNinjaById(String ninjaId) {
        Optional<NinjaModel> foundNinja = ninjaRepository.findById(UUID.fromString(ninjaId));
        return foundNinja.orElse(null);
    };

    public NinjaDTO update(String ninjaId, NinjaDTO updatedNinja) {
        Optional<NinjaModel> foundNinja = ninjaRepository.findById(UUID.fromString(ninjaId));

        if(ninjaRepository.existsById(foundNinja.get().getId())) {
            NinjaModel ninja = ninjaRepository.save(ninjaMapper.toModel(updatedNinja));
            return ninjaMapper.toDTO(ninjaMapper.toModel(updatedNinja));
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
