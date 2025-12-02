package com.test.entities;

import jakarta.persistence.Column;

import java.util.Scanner;

public class MotorcycleEntity extends VehicleEntity {

    @Column(name = "sidecar", nullable = false)
    public boolean hasSidecar;

    public MotorcycleEntity() {

    }

    public MotorcycleEntity(String make, String model, int year, boolean hasSidecar) {
        super(make, model, year);
        this.hasSidecar = hasSidecar;
    }

    public void initialize(){
        Scanner input = new Scanner(System.in);
        System.out.println("Creating New Motorcycle");

        System.out.print("Enter Make: ");
        String make = input.nextLine();
        setMake(make);

        System.out.print("Enter Model: ");
        String model = input.nextLine();
        setModel(model);

        System.out.print("Enter Year: ");
        int year = Integer.parseInt(input.nextLine());
        setYear(year);
        System.out.print("Does it have a sidecar?: ");
        boolean doors = Boolean.parseBoolean(input.nextLine());
        setHasSidecar(doors);

        System.out.println("Motorcycle Created Successfully!");
    }

    public void edit(){
        Scanner input = new Scanner(System.in);
        System.out.println("Editing Motorcycle: ");
        System.out.print("Enter new Make (current: '"+getMake()+"'): ");
        setMake(input.nextLine());
        System.out.print("Enter new Model (current: '"+getModel()+"'): ");
        setModel(input.nextLine());
        System.out.print("Enter new Year (current: '"+getYear()+"'): ");
        setYear(Integer.parseInt(input.nextLine()));
        System.out.print("Does it have a sidecar? (current: '"+getHasSidecar()+"'): ");
        setHasSidecar(Boolean.parseBoolean(input.nextLine()));
        System.out.println("Motorcycle Edited Successfully!");
    }

    public boolean getHasSidecar() {
        return hasSidecar;
    }

    public void setHasSidecar(boolean hasSidecar) {
        this.hasSidecar = hasSidecar;
    }
}
