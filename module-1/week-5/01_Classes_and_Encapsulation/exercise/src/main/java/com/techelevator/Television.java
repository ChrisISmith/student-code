package com.techelevator;

public class Television {
    // Add the instance variables
    private boolean isOn;
    private int currentChannel = 3;
    private int currentVolume = 2;

    public boolean isOn() {
        return isOn;
    }
    public int getCurrentChannel() {
        return currentChannel;
    }
    public int getCurrentVolume() {
        return currentVolume;
    }

    public void turnOff(){
        isOn = false;
    }
    public void turnOn() {
        isOn = true;
        this.currentChannel = 3;
        this.currentVolume = 2;
    }
    public void changeChannel(int newChannel) {
        if(isOn == true) {
            if (newChannel >= 3 && newChannel <= 18){
                this.currentChannel = newChannel;
            }
        }
    }
    public void channelUp() {
        if(isOn == true) {
            if( currentChannel < 18) {
                this.currentChannel++;
            }else {
                this.currentChannel = 3;
            }
        }
    }
    public void channelDown() {
        if(isOn == true) {
            if( currentChannel > 3) {
                this.currentChannel--;
            }else {
                this.currentChannel = 18;
            }
        }
    }
    public void raiseVolume() {
        if (isOn == true) {
            if (currentVolume < 10) {
                this.currentVolume++;
            }
        }
    }
    public void lowerVolume() {
        if (isOn == true) {
            if (currentVolume > 0) {
                this.currentVolume--;
            }
        }
    }
}
