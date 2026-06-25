package cabbooking.service;

import cabbooking.model.Driver;
import cabbooking.model.Ride;
import cabbooking.model.User;
import cabbooking.repository.DriverRepository;
import cabbooking.repository.RideRepository;
import cabbooking.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RideService {

    private final RideRepository rideRepository;
    private final DriverRepository driverRepository;
    private final UserRepository userRepository;

    public RideService(
            RideRepository rideRepository,
            DriverRepository driverRepository,
            UserRepository userRepository
    ) {
        this.rideRepository = rideRepository;
        this.driverRepository = driverRepository;
        this.userRepository = userRepository;
    }

    // 🚖 Request Ride (pickup → drop)
    public Ride requestRide(Long userId,
                            double pickupLat,
                            double pickupLng,
                            double dropLat,
                            double dropLng) {

        User user = userRepository.findById(userId).orElseThrow();

        Driver nearestDriver =
                findNearestDriver(pickupLat, pickupLng);

        double distance =
                calculateDistance(
                        pickupLat,
                        pickupLng,
                        dropLat,
                        dropLng
                );

        double fare =
                40 + (distance * 12);

        double eta =
                (distance / 30) * 60;

        Ride ride = new Ride();

        ride.setUser(user);
        ride.setDriver(nearestDriver);

        ride.setPickupLat(pickupLat);
        ride.setPickupLng(pickupLng);

        ride.setDropLat(dropLat);
        ride.setDropLng(dropLng);

        ride.setDistance(distance);
        ride.setFare(fare);
        ride.setEta(eta);

        ride.setStatus("REQUESTED");

        return rideRepository.save(ride);
    }


    // 🚗 Assign driver manually (optional lifecycle step)
    public Ride assignDriver(Long rideId) {

        Ride ride = rideRepository.findById(rideId).orElseThrow();

        ride.setStatus("ASSIGNED");

        return rideRepository.save(ride);
    }


    // ▶ Start ride
    public Ride startRide(Long rideId) {

        Ride ride = rideRepository.findById(rideId).orElseThrow();

        ride.setStatus("STARTED");

        return rideRepository.save(ride);
    }


    // ✅ Complete ride
    public Ride completeRide(Long rideId) {

        Ride ride = rideRepository.findById(rideId).orElseThrow();

        ride.setStatus("COMPLETED");

        return rideRepository.save(ride);
    }


    // 📍 Find nearest available driver
    public Driver findNearestDriver(double lat, double lng) {

        List<Driver> drivers =
                driverRepository.findAll();

        Driver nearestDriver = null;

        double minDistance = Double.MAX_VALUE;

        for (Driver driver : drivers) {

            if (!driver.isAvailable())
                continue;

            double distance =
                    calculateDistance(
                            lat,
                            lng,
                            driver.getLatitude(),
                            driver.getLongitude()
                    );

            if (distance < minDistance) {

                minDistance = distance;

                nearestDriver = driver;
            }
        }

        if (nearestDriver == null)
            throw new RuntimeException("No available drivers");

        return nearestDriver;
    }


    // 📏 Haversine Distance Formula
    public double calculateDistance(
            double lat1,
            double lon1,
            double lat2,
            double lon2
    ) {

        final int R = 6371;

        double latDistance =
                Math.toRadians(lat2 - lat1);

        double lonDistance =
                Math.toRadians(lon2 - lon1);

        double a =
                Math.sin(latDistance / 2)
                        * Math.sin(latDistance / 2)
                        +
                        Math.cos(Math.toRadians(lat1))
                                * Math.cos(Math.toRadians(lat2))
                                *
                                Math.sin(lonDistance / 2)
                                * Math.sin(lonDistance / 2);

        double c =
                2 * Math.atan2(
                        Math.sqrt(a),
                        Math.sqrt(1 - a)
                );

        return R * c;
    }
}