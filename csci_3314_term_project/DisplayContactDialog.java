package com.example.csci_3314_term_project;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import org.w3c.dom.Text;

public class DisplayContactDialog extends Dialog {
    EditText DisplayName;
    EditText DisplayPhoneNumber;
    Button SaveInfo; //this will just return to the MainActivity for now (adding/updating will be added when search and this is fully completed
    Button DeleteInfo;
    String Name;
    String FinalName;
    String PhoneNum;
    MyDBHandler dbHandler;
    String NewName;
    String NewPNum;

    public DisplayContactDialog(Context context, String Name, String PhoneNum)
    {
        super(context);

        setContentView(R.layout.displaycontact);

        dbHandler = new MyDBHandler(getContext(), null, null, 1);

        this.Name = Name;
        this.PhoneNum = PhoneNum;

        DisplayName = findViewById(R.id.ContactName);
        DisplayPhoneNumber = findViewById(R.id.ContactPnumber);
        SaveInfo = findViewById(R.id.Savebtn);
        DeleteInfo = findViewById(R.id.Deletebtn);

        DisplayName.setText(Name);
        DisplayPhoneNumber.setText(PhoneNum);
        NewName = "";
        NewPNum = "";

        SaveInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (Name.equals("Erick"))
                {
                    FinalName = Name;
                }
                else
                {
                    FinalName = Name + "|";
                }

                dbHandler.DeleteRow(FinalName, PhoneNum);

                NewName = DisplayName.getText().toString();
                NewPNum = DisplayPhoneNumber.getText().toString();

                String NewNewName = NewName + "|";

                dbHandler.saveContact(NewNewName, NewPNum);

                dismiss();
            }
        });

        DeleteInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //need to create a way to get entire data into here (Ex: Amy, 3333333333)
                //then make a method to delete the row
                //the delete does work but now it needs to be resetted before that happens, need to figure out how to delete in real time
                //need to make a special case for the grouped up test cases, need to figure out how to remove them from the recycleview
                //without that special case, if its selected then the whole thing will crash
                //on second though, I am just gonna get rid of that special case in general so I don't have to worry about it
                //got rid of special case, now need to implement real time deletion

                if (Name.equals("Erick"))
                {
                    FinalName = Name;
                }
                else
                {
                    FinalName = Name + "|";
                }

                dbHandler.DeleteRow(FinalName, PhoneNum);
                //then dismiss
                dismiss();
            }
        });
    }


}
