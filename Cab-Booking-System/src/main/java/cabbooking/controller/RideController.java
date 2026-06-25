package cabbooking.controller;

import cabbooking.model.*;
import cabbooking.service.RideService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ride")
public class RideController {

private final RideService rideService;

public RideController(RideService rideService){
this.rideService=rideService;
}

@PostMapping("/request")
public Ride requestRide(@RequestParam Long userId,
@RequestParam double pickupLat,
@RequestParam double pickupLng,
@RequestParam double destLat,
@RequestParam double destLng){

return rideService.requestRide(
userId,pickupLat,pickupLng,destLat,destLng);
}

@PostMapping("/start")
public Ride startRide(@RequestParam Long rideId){
return rideService.startRide(rideId);
}

@PostMapping("/complete")
public Ride completeRide(@RequestParam Long rideId){
return rideService.completeRide(rideId);
}
}