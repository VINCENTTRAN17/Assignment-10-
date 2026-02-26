
package ASSIGNMENT10;

import java.util.Scanner;

public class MeetingRoom extends Room {
    private int capacity;

    public MeetingRoom() {}

    public MeetingRoom(String id, String name, double baseCost, int capacity) {
        super(id, name, baseCost);
        this.capacity = capacity;
    }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    @Override
    public void addRoom() {
        super.addRoom();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Capacity: ");
        capacity = sc.nextInt();
    }

    @Override
    public void updateRoom() {
        super.updateRoom();
        Scanner sc = new Scanner(System.in);
        System.out.print("Update Capacity: ");
        capacity = sc.nextInt();
    }

    @Override
    public void displayDetails() {
        System.out.println("Meeting Room | ID: " + getId()
                + " | Name: " + getName()
                + " | Cost: " + getBaseCost()
                + " | Capacity: " + capacity);
    }
}

