package ASSIGNMENT10;


import java.util.Scanner;

public abstract class Room implements IRoom {
    private String id;
    private String name;
    private double baseCost;

    public Room() {}

    public Room(String id, String name, double baseCost) {
        this.id = id;
        this.name = name;
        this.baseCost = baseCost;
    }

   
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getBaseCost() { return baseCost; }
    public void setBaseCost(double baseCost) { this.baseCost = baseCost; }

    
    @Override
    public void addRoom() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ID: ");
        id = sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Base Cost: ");
        baseCost = sc.nextDouble();
    }

    @Override
    public void updateRoom() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Update Name: ");
        name = sc.nextLine();
        System.out.print("Update Base Cost: ");
        baseCost = sc.nextDouble();
    }

    @Override
    public abstract void displayDetails();
}
