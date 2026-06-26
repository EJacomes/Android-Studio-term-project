package com.example.csci_3314_term_project;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EditContact extends AppCompatActivity {

    MyDBHandler dbHandler; //the first this may or may not be connected to this activity
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_contact);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText Name = (EditText) findViewById(R.id.editName);
        EditText PhoneNumber = (EditText) findViewById(R.id.editTextPhone);
        Spinner PGroup = (Spinner) findViewById(R.id.ContactGroup);
        Button AddContact = (Button) findViewById(R.id.Addbtn);
        final String[] Groups = {"Mobile", "Landline", "Work", "Home"};
        dbHandler = new MyDBHandler(EditContact.this, null, null, 1);

        //add button function to store value in dbHandler
        AddContact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = Name.getText().toString();
                String NameUpdate = name + "|";

                String phonenumber = PhoneNumber.getText().toString();
                int PGroupPosition = PGroup.getSelectedItemPosition();

                String strPGroupPosition = PGroupPosition + "";
                String group = Groups[PGroupPosition];
                //insert this into the database
                //if this way doesn't work then do the way where the rank is being compared to the db to see if the rank is taken then increase the current rank value
                //12/1 update: rank is no more, I don't know why I added it
                //instead of rank, I could make an arraylist of names based on the input and make a method to return it
                //I would have to make a different class for that in order for the name to be stored in arraylist and then use a getter method to get
                //this class would be called in both this class and mainactivity

                //12/2: make something to where once the string is called from EditText to be name + "|";
                //then insert that new variable holding that into the database
                dbHandler.saveContact(NameUpdate, phonenumber);
                //start activity
                startActivity(new Intent(EditContact.this, MainActivity.class));
            }
        });
    }
}