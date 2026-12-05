package dev.java10x.NinjaRegister.Ninjas;

import org.apache.tomcat.util.json.JSONParser;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class NinjaService {
    private NinjaRepository ninjaRepository;

    public NinjaService(NinjaRepository ninjaRepository) {
        this.ninjaRepository = ninjaRepository;
    }

    public List<NinjaModel> listAllNinjas() {
        List<NinjaModel> ninjas = ninjaRepository.findAll();
         return ninjas;
    }

}
