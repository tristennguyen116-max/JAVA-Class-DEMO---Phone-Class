package com.pluralsight;

public class PhoneUser {

    // Method: makeCall
    public void makeCall(Phone phone) {
        System.out.println("Phone Battery Checker");
        System.out.println("Updating new Battery Life from " + phone.brand + " " + phone.model);
    }

    // Main method to test everything
    public static void main(String[] args) {
        Phone myPhone = new Phone("Apple", "iPhone 12");
        Battery myBattery = new Battery(50);

        PhoneUser user = new PhoneUser();
        user.makeCall(myPhone);

        // Using getters
        System.out.println("Battery: " + myBattery.getPercentage() + "%");

        // Using setters
        myBattery.setPercentage(100);
        System.out.println("Updated Battery: " + myBattery.getPercentage() + "%");
    }
}

