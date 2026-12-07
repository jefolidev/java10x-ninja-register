package dev.java10x.NinjaRegister.Ninjas;

import dev.java10x.NinjaRegister.Missions.MissionsModel;
import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.ColumnDefault;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "ninja_user")
@NoArgsConstructor
@AllArgsConstructor
public class NinjaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Getter
    @Setter
    private UUID id;

    @Setter
    @Getter
    private String name;

    @Setter
    @Getter
    @Column(unique = true)
    private String email; 

    @Setter
    @Getter
    private int age;

    @Setter
    @Getter
    @ManyToOne
    @JoinColumn(name = "missions_id") // Foreign Key
    private MissionsModel currentMission;

    @Setter
    @Getter
    @Column(name = "rank")
    private String rank;

    @Setter
    @Getter
    @Column(name = "is_disabled", nullable = false)
    @ColumnDefault("true")
    private boolean isDisabled = false;

    public NinjaModel(String name, String email, int age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }
}
