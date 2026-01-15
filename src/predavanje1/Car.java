package predavanje1;

public class Car {
private String make;
private String model;
private int year;

public car() {
	this.make= "unknown";
	this.model= "unknown";
	this.year = 2023;	
}
public car(String make, String model, int year) {
	this.make=make;
	this.model=model;
	this.year=year;
}
public String toString() {
    return "Car make: " + this.make + ", model: " + this.model + ", year: " + this.year;
}
}

