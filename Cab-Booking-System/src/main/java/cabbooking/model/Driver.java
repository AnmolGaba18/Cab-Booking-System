package cabbooking.model;

import jakarta.persistence.*;

@Entity
public class Driver {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String name;
private double latitude;
private double longitude;
private boolean available;

public Driver(){}

public Driver(String name,double latitude,double longitude){
this.name=name;
this.latitude=latitude;
this.longitude=longitude;
this.available=true;
}

public Long getId(){return id;}
public String getName(){return name;}
public double getLatitude(){return latitude;}
public double getLongitude(){return longitude;}
public boolean isAvailable(){return available;}

public void setAvailable(boolean available){
this.available=available;
}
}