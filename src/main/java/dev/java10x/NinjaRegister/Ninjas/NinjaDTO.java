package dev.java10x.NinjaRegister.Ninjas;

import dev.java10x.NinjaRegister.Missions.MissionsModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NinjaDTO {
    private UUID id;
    private String name;
    private String email;
    private int age;
    private MissionsModel currentMission;
    private String rank;
    private boolean isDisabled;
}