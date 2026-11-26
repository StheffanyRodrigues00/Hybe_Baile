package com.dest1.Hybe_baile.Controllers;

import com.dest1.Hybe_baile.Entities.HybeBaile;
import com.dest1.Hybe_baile.Repositories.HBRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("Api/Hybe-baile")
@RestController
public class HBController {

    @Autowired

    private final HBRepository repository;
    public HBController(HBRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<HybeBaile> mostrar(){
        return repository.findAll();
    }
    @PostMapping
    public void criando(@RequestBody HybeBaile h){
        repository.save(h);
    }
    //Crie o Delete
}
