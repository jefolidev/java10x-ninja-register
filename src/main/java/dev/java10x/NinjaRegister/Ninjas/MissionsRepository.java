package dev.java10x.NinjaRegister.Ninjas;

import dev.java10x.NinjaRegister.Missions.MissionsModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MissionsRepository extends JpaRepository<MissionsModel, Long> {
}
