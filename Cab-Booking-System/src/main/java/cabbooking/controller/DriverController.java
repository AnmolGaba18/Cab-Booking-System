package cabbooking.controller;

import cabbooking.model.Driver;
import cabbooking.repository.DriverRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/driver")
public class DriverController {

private final DriverRepository repo;

public DriverController(DriverRepository repo){
this.repo=repo;
}

@PostMapping("/add")
public Driver add(@RequestBody Driver d){
return repo.save(d);
}

@GetMapping("/all")
public List<Driver> all(){
return repo.findAll();
}

@PutMapping("/status")
public Driver status(@RequestParam Long id,
@RequestParam boolean available){

Driver d=repo.findById(id).get();
d.setAvailable(available);

return repo.save(d);
}
}