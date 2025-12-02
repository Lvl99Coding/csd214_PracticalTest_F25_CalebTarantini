package com.test.entities;

import jakarta.persistence.Column;

import java.util.Scanner;

public class CarEntity extends VehicleEntity {

    @Column(name = "doors", nullable = false)
    public int numDoors;

    public CarEntity() {

    }

    public CarEntity(String make, String model, int year, int numDoors) {
        super(make, model, year);
        this.numDoors = numDoors;
    }

    public void initialize(){
        Scanner input = new Scanner(System.in);
        System.out.println("Creating New Car");

        System.out.print("Enter Make: ");
        String make = input.nextLine();
        setMake(make);

        System.out.print("Enter Model: ");
        String model = input.nextLine();
        setModel(model);

        System.out.print("Enter Year: ");
        int year = Integer.parseInt(input.nextLine());
        setYear(year);
        System.out.print("Enter Number of Doors: ");
        int doors = Integer.parseInt(input.nextLine());
        setNumDoors(doors);

        System.out.println("Car Created Successfully!");
    }

    public void edit() {
        Scanner input = new Scanner(System.in);
        System.out.println("Editing Car: ");
        System.out.print("Enter new Make (current: '"+getMake()+"'): ");
        setMake(input.nextLine());
        System.out.print("Enter new Model (current: '"+getModel()+"'): ");
        setModel(input.nextLine());
        System.out.print("Enter new Year (current: '"+getYear()+"'): ");
        setYear(Integer.parseInt(input.nextLine()));
        System.out.print("Enter new Number of Doors (current: '"+getNumDoors()+"'): ");
        setNumDoors(Integer.parseInt(input.nextLine()));
        System.out.println("Car Edited Successfully!");

    }

    public int getNumDoors() {
        return numDoors;
    }

    public void setNumDoors(int numDoors) {
        this.numDoors = numDoors;
    }
}
