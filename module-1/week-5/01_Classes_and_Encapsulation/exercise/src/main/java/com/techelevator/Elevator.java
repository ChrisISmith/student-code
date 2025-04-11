package com.techelevator;

public class Elevator {
    // Add the instance variables
    private int currentFloor;
    private int numberOfFloors;
    private boolean isDoorOpen;

    public int getCurrentFloor() {
        return currentFloor;
    }
    public int getNumberOfFloors() {
        return numberOfFloors;
    }
    public boolean isDoorOpen() {
        return isDoorOpen;
    }

    public Elevator(int numberOfLevels){
        this.numberOfFloors = numberOfLevels;
        this.currentFloor = 1; // Default starting floor
    }

    public void openDoor(){
        isDoorOpen = true;
    }
    public void closeDoor(){
        isDoorOpen = false;
    }
    public void goUp(int desiredFloor){
        if(isDoorOpen == false ){ // as long as the door isn't open.
            if (desiredFloor <= numberOfFloors) { // The elevator can't go past the last floor.
                while (currentFloor < desiredFloor){ // sends the elevator upward to the desired floor
                    currentFloor++;
                }
            }
        }
    }
    public void goDown(int desiredFloor){
        if(isDoorOpen == false ){ // as long as the door isn't open.
            if (desiredFloor >= 1) { // It can't go past floor one.
                while (currentFloor > desiredFloor){ // sends the elevator downward to the desired floor
                    currentFloor--;
                }
            }
        }
    }

}
