package cabbooking.controller;

import cabbooking.model.User;
import cabbooking.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

private final UserRepository repo;

public UserController(UserRepository repo){
this.repo=repo;
}

@PostMapping("/add")
public User add(@RequestParam String name,
@RequestParam double lat,
@RequestParam double lng){

return repo.save(new User(name,lat,lng));
}

@GetMapping("/all")
public List<User> all(){
return repo.findAll();
}
}