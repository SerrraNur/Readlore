package org.example.model;

public class Customer {
    private int customerId;
    private String customerName;
    private String customerSurname;
    private String phoneNumber;
    private String email;
    private String address;
    private String password;

    public Customer() {}

    public Customer(int customerId, String customerName, String customerSurname,
                    String phoneNumber, String email, String address) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerSurname = customerSurname;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
    }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerSurname() { return customerSurname; }
    public void setCustomerSurname(String customerSurname) { this.customerSurname = customerSurname; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}