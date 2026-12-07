package dev.java10x.NinjaRegister.Ninjas;

import org.apache.tomcat.util.json.JSONParser;
import org.hibernate.annotations.NotFound;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class NinjaService {
    private final NinjaRepository ninjaRepository;
    private final NinjaMapper ninjaMapper;

    public NinjaService(NinjaRepository ninjaRepository, NinjaMapper ninjaMapper) {
        this.ninjaRepository = ninjaRepository;
        this.ninjaMapper = ninjaMapper;
    }

    public NinjaDTO create(NinjaDTO rawNinja) {
        NinjaModel ninja = ninjaRepository.save(ninjaMapper.toModel(rawNinja));;

        return ninjaMapper.toDTO(ninja);
    }

    public List<NinjaDTO> listAllNinjas() {
        List<NinjaModel> ninjas = ninjaRepository.findAll();
        return ninjas
                .stream()
                .map(ninjaMapper::toDTO)
                .collect(Collectors.toList());
    };

    public NinjaDTO findNinjaById(String ninjaId) {
        Optional<NinjaModel> foundNinja = ninjaRepository.findById(UUID.fromString(ninjaId));
        return foundNinja.map(ninjaMapper::toDTO).orElse(null);
    };

    public NinjaDTO update(String ninjaId, NinjaDTO updatedNinja) {
        Optional<NinjaModel> foundNinja = ninjaRepository.findById(UUID.fromString(ninjaId));

        if(foundNinja.isPresent()) {
            NinjaModel ninja = ninjaRepository.save(ninjaMapper.toModel(updatedNinja));
            ninja.setId(UUID.fromString(ninjaId));
            return ninjaMapper.toDTO(ninjaMapper.toModel(updatedNinja));
        };

        throw new Error("Ninja not found.");
    }

    public void deleteNinjaById(String ninjaId) {
        Optional<NinjaModel> foundNinja = ninjaRepository.findById(UUID.fromString(ninjaId));

        if(foundNinja.isEmpty()) throw new Error("Ninja not found.");

        ninjaRepository.delete(foundNinja.get());
    }

    public void enableNinja(String ninjaId) {
        Optional<NinjaModel> foundNinja = ninjaRepository.findById(UUID.fromString(ninjaId));

        if(foundNinja.isPresent()) {
            if(!foundNinja.get().isDisabled()) throw new Error("Ninja already enabled.");
            foundNinja.get().setDisabled(false);
            ninjaRepository.save(foundNinja.get());
        }

        throw new Error("Ninja not found.");

    }

    public void disableNinja(String ninjaId) {
        Optional<NinjaModel> foundNinja = ninjaRepository.findById(UUID.fromString(ninjaId));

        if(foundNinja.isPresent()) {
            if(foundNinja.get().isDisabled()) throw new Error("Ninja already disabled.");
            foundNinja.get().setDisabled(true);
            ninjaRepository.save(foundNinja.get());
        }

        throw new Error("Ninja not found.");
    }
}
