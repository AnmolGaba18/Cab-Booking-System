package cabbooking.model;

import jakarta.persistence.*;

@Entity
public class User {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String name;
private double latitude;
private double longitude;

public User(){}

public User(String name,double latitude,double longitude){
this.name=name;
this.latitude=latitude;
this.longitude=longitude;
}

public Long getId(){return id;}
public String getName(){return name;}
public double getLatitude(){return latitude;}
public double getLongitude(){return longitude;}

public void setLatitude(double latitude){
this.latitude=latitude;
}

public void setLongitude(double longitude){
this.longitude=longitude;
}
}