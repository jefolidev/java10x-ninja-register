package dev.java10x.NinjaRegister.Missions;

import com.fasterxml.jackson.annotation.JsonIgnore;
import dev.java10x.NinjaRegister.Missions.Utils.Dificulty;
import dev.java10x.NinjaRegister.Missions.Utils.Status;
import dev.java10x.NinjaRegister.Ninjas.NinjaModel;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "missions")
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MissionsModel {
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private long id;

    @Setter
    @Getter
    private String description;

    @Setter
    @Getter
    private Dificulty dificulty;

    @Setter
    @Getter
    private Status status;

    @Setter
    @Getter
    @JsonIgnore
    @OneToMany(mappedBy = "currentMission" )
    private List<NinjaModel> ninjas;
}
