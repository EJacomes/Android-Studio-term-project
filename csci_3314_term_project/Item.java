package com.example.csci_3314_term_project;

import android.provider.ContactsContract;

import java.io.Serializable;

public class Item implements Serializable {
    private String ContactName;
    private String PhoneNumber;

    public Item(String ContactName, String PhoneNumber)
    {
        this.ContactName = ContactName;
        this.PhoneNumber = PhoneNumber;
    }

    public String getName()
    {
        return ContactName;
    }

    public String getNumber()
    {
        return PhoneNumber;
    }
}
