package com.example.ClubQRScanner.dto;

public class AuthorizationResponse {

    private String lastName;
    private String firstName;
    private String middleName;


    public AuthorizationResponse(String lastName, String firstName, String middleName) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }
}
