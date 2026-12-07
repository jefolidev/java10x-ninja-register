package dev.java10x.NinjaRegister.Ninjas;

import org.springframework.stereotype.Component;

@Component
public class NinjaMapper {
    public NinjaModel toModel(NinjaDTO ninjaDTO) {
        NinjaModel ninja = new NinjaModel();

        ninja.setId(ninjaDTO.getId());
        ninja.setName(ninjaDTO.getName());
        ninja.setEmail(ninjaDTO.getEmail());
        ninja.setAge(ninjaDTO.getAge());
        ninja.setCurrentMission(ninjaDTO.getCurrentMission());
        ninja.setRank(ninjaDTO.getRank());
        ninja.setDisabled(ninjaDTO.isDisabled());

        return ninja;
    };

    public NinjaDTO toDTO(NinjaModel ninjaModel) {
        NinjaDTO ninja = new NinjaDTO();

        ninja.setId(ninjaModel.getId());
        ninja.setName(ninjaModel.getName());
        ninja.setEmail(ninjaModel.getEmail());
        ninja.setAge(ninjaModel.getAge());
        ninja.setCurrentMission(ninjaModel.getCurrentMission());
        ninja.setRank(ninjaModel.getRank());
        ninja.setDisabled(ninjaModel.isDisabled());

        return ninja;
    }
}
