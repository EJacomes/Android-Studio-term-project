package com.example.csci_3314_term_project;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import org.w3c.dom.Text;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MyRecyclerViewAdapter extends RecyclerView.Adapter<MyRecyclerViewAdapter.ViewHolder> {

    private int ListItemLayout;
    private ArrayList<Item> itemList;

    public int getItemCount()
    {
        if (itemList == null)
        {
            return 0;
        }
        else
        {
            return itemList.size();
        }
    }

    public MyRecyclerViewAdapter(int layoutId, ArrayList<Item> itemList)
    {
        ListItemLayout = layoutId;
        this.itemList = itemList;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType)
    {
        View view = LayoutInflater.from(parent.getContext()).inflate(ListItemLayout, parent, false);
        ViewHolder myViewHolder = new ViewHolder(view);
        return myViewHolder;
    }

    public void onBindViewHolder(final ViewHolder holder, final int listPosition)
    {
        //textview PhoneName is called Name for the holder.
        //textview PhoneNumber is called PhoneNumber for the holder.
        holder.Name.setText(itemList.get(listPosition).getName());
        holder.PhoneNumber.setText(itemList.get(listPosition).getNumber());
    }

    static class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener
    {
        public TextView Name;
        public TextView PhoneNumber;

        public ViewHolder(View itemView)
        {
            super(itemView);
            itemView.setOnClickListener(this);
            Name = (TextView) itemView.findViewById(R.id.PhoneName);
            PhoneNumber = (TextView) itemView.findViewById(R.id.PhoneNumber);
        }

        public void onClick(View view)
        {
            //Amy and 534346347 are just placeholders untill I can make the real deal
            String name = Name.getText().toString();
            String phonenum = PhoneNumber.getText().toString();
            Toast.makeText(view.getContext(), name, Toast.LENGTH_LONG).show();
            Toast.makeText(view.getContext(), phonenum, Toast.LENGTH_LONG).show();
            DisplayContactDialog DisplayContact = new DisplayContactDialog(view.getContext(), name, phonenum);
            DisplayContact.show();
            DisplayContact.setOnDismissListener(new DialogInterface.OnDismissListener() {
                @Override
                public void onDismiss(DialogInterface dialog) {
                    Toast.makeText(view.getContext(), "Dismissed", Toast.LENGTH_LONG).show();
                }
            });

        }
    }

}
