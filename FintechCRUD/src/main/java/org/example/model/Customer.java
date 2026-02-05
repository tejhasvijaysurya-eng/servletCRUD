package org.example.model;

public class Customer {
    public int customerId;
    public String customerName;
    public String mobileNo;

    public Customer(){

    }
    public Customer(int customerId,String customerName,String mobileNo){

        this.customerId = customerId;
        this.customerName = customerName;
        this.mobileNo = mobileNo;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
}
