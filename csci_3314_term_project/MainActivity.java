package com.example.csci_3314_term_project;

import android.content.Intent;
import android.content.SharedPreferences;
import android.media.Image;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.jar.Attributes;

public class MainActivity extends AppCompatActivity {

    ArrayList<String> PName;
    ArrayList<String> PNum;
    ArrayList<Item> itemList;
    RecyclerView recyclerView;
    MyRecyclerViewAdapter myAdapter;
    MyDBHandler dbHandler;
    SearchView searchView;
    ImageView AddPlus;
    Button Reset;
    int dbAmount;
    ArrayList<String> NameList; //this list will get the names of the arraylist in the namestorage class
    ArrayList<String> CompareOnly; //this is used only to get the full version (ex: Amy|) to use in the DB
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //declare the imageview and search bar
        AddPlus = (ImageView) findViewById(R.id.addplus);

        searchView = (SearchView) findViewById(R.id.search);

        Reset = (Button) findViewById(R.id.ResetBtn);

        itemList = new ArrayList<>(); //this for the info in the database

        PName = new ArrayList<>();

        PNum =  new ArrayList<>();

        dbHandler = new MyDBHandler(this, null, null, 1);

        NameList = new ArrayList<>();

        CompareOnly = new ArrayList<>();

        /*Debugging method: make a method in MyDBHandler that is this statement
        * "Select NAME FROM TABLE and insert it into a string var and run a toast message
        * Toast just wants to stop working but log.d shows that the method works*/
        String NamesSQL = dbHandler.getName();
        String PhoneNumSQL = dbHandler.getPhoneNumber();

        /*Results show that it functions where the inputted name goes in the front and each time
        * a new name is inputted, the other names get pushed back
        * result: DaveErickavdmkrrvgbyy
        * Have to figure out how to divide the data into pieces to store in the itemlist since NameList isn't working
        * This is a hail mary, I need something to work in my favor
        *
        * On how to divide the string up, the result would have to be deleted first to clear the data
        * that statement would be deleted once it ran once to prevent the db getting deleted everytime
        * then in EditContact, I would try to add a | to the name when gotten from the textfield to ensure
        * that there is a reference to divide up the names apart into the list
        * EX: Dave|Erick|Steve|Aish|
        * 12/2 update: im not gonna be deleting DaveErickavdmkrrvgbyy, I can use this as a reference or just add this as this wrapped
        * entrie in the recyclerviewer as DaveErickavdmkrrvgbyy, 73755656427333675344665555464633
        * instead of deleting them which will take up time, I need to make an algorithm where the
        * | is use a stopping point for a name to be put into a variable which be put in the list then
        * once that string is iterated then use the getName method or just straight up put the names
        * in the arraylist in the itemList
        * update 6:15: so the name when entered in the database is entered alphabetically
        * so the result is this: DaveDev|ErickJames|avdmkrrvgbyy
        * Comfirmed as the imput of Amy results in Amy|DaveDev|ErickJames|avdmkrrvgbyy
        * Pivot points: Dave, Erick, and avdmkrrvgbyy
        * Since the phone numbers of Dave and Erick would be known then no need to make smt up
        * But avdmkrrvgbyy, a phone number will need to be made up
        * When the algorithm calls on Dave or Erick, there would need to be a different check made to ensure they
        * are the right literals to do a different statement since it doesn't end with a |*/

        //algorithm go
        //NamesSQL will be used to break up the string
        //don't directly put the name from the database into the string arraylist but rather put it in the string
        //var in the arraylist
        //phone will be figured out later
        //CompareOnly wil be used to for pulling up the rows that | in them (Ex: getName(CompareOnly.get(i))

        String CurrentName = "";
        String ForSQLOnly = "";

        for (int i = 0; i < NamesSQL.length(); i++)
        {
            if (i + 1 == NamesSQL.length())
            {
                CurrentName = CurrentName + NamesSQL.substring(i);
                if (CurrentName.equals("avdmkrrvgbyy"))
                {
                    CurrentName = "";
                    ForSQLOnly = "";
                    break;
                    /*no compareonly insert here since they are a group of test entires that are combined
                    * together to the point it would be hard to break them up*/
                }
                else if (NamesSQL.substring(i).equals("|"))
                {
                    NameList.add(CurrentName);
                    CurrentName = "";
                    ForSQLOnly = ForSQLOnly + NamesSQL.substring(i);
                    CompareOnly.add(ForSQLOnly);
                    ForSQLOnly = "";
                    break;
                }
            }
            else
            {
                //have a conditional where the name is completed
                if ((NamesSQL.substring(i, i+1)).equals("|"))
                {
                    NameList.add(CurrentName);
                    CurrentName = "";
                    ForSQLOnly = ForSQLOnly + NamesSQL.substring(i, i+1);
                    CompareOnly.add(ForSQLOnly);
                    ForSQLOnly = "";
                }
                else
                {
                    //CurrentName = CurrentName + NamesSQL.substring(i, i+1);
                    //ForSQLOnly = ForSQLOnly + NamesSQL.substring(i, i+1);

                    //compare if the string formed is one of the pivot points
                    if (CurrentName.equals("Dave") || CurrentName.equals("Erick"))
                    {
                        NameList.add(CurrentName);
                        CompareOnly.add(ForSQLOnly);
                        CurrentName = "";
                        CurrentName = CurrentName + NamesSQL.substring(i, i+1);
                        ForSQLOnly = "";
                        ForSQLOnly = ForSQLOnly + NamesSQL.substring(i, i+1);
                    }
                    else
                    {
                        CurrentName = CurrentName + NamesSQL.substring(i, i+1);
                        ForSQLOnly = ForSQLOnly + NamesSQL.substring(i, i+1);
                    }
                }
            }


        }

        //only when the NameList lands on avdmkrrvgbyy
        //avdmkrrvgbyy will be the last element by nature
        String SpecialCase = "555555550";

        //CompareOnly will be n-1 size unlike NameList size of n
        if (NameList.size() > 0)
        {
            //make a conditional where if i - 1 is equal to the CompareOnly.size()
            for (int i = 0; i < NameList.size(); i++)
            {
                if (NameList.get(i).equals("avdmkrrvgbyy"))
                {
                    itemList.add(new Item("avdmkrrvgbyy", SpecialCase)); //will never happen but is left there as a precaution
                }
                else
                {
                    /*this will be a test case where a conditional to check to see if
                    *i - 1 is equal to the CompareOnly.size() isn't used */

                    //need to invesgate this later
                    //PName.add(NameList.get(i));

                    //this doesn't cause crashing issues
                    //PName.add(dbHandler.getName(CompareOnly.get(i)));
                    PName.add(NameList.get(i));
                    PNum.add(dbHandler.getPhoneNumber(CompareOnly.get(i)));
                    itemList.add(new Item(PName.get(i), PNum.get(i)));

                    //if this doesn't work then make a test for loop where a toast message would display the contents of db using compareonly
                }
            }
        }

        //went this activity opens up, it show already show the recyclerviewer and when the button on editcontact is clicked then it show the database entries
        //how it would go to get the data from database to recyclerview, data from database -> arraylist (one for name, one for phone number) -> item arraylist -> recyclerview

        //insert code to begin the process
        //Toast.makeText(MainActivity.this, "before if statement", Toast.LENGTH_LONG).show();

        dbAmount = dbHandler.getdbCount();
        String dba = dbAmount + " ";

        /*another thing noticed is that when there is a contact that is saved to the database due to
        * the getting rid of group and group_position col but an issue that is being encounter is that
        * the rows aren't getting deleted when the program stops or reset, this could be causing
        * an issue where there is rows that are saved but are not being moved to the NameList arraylist
        * so when the statement NameList.get(i) is called it causes the crash because there is nothing to be pulled from
        * solution to fix this issue of crashing to make a semaphore system where once the button is clicked that
        * it sets a var to 1 which can allow access to the loop
        *
        * old comment saved for progress purposes*/


        recyclerView = (RecyclerView) findViewById(R.id.ContactInfo);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        myAdapter = new MyRecyclerViewAdapter(R.layout.layout_row, itemList);
        recyclerView.setAdapter(myAdapter);

        AddPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, EditContact.class));
            }
        });

        Reset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, MainActivity.class));
            }
        });

    searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
        /*How this will work is that once the input is gotten from typing from the searchview,
        * Then use method in the MyDBHandler that will count the row based on the rows that contain the name
        * or parts of that name which will serve as the limit for the FOR loop that will put the names in a new arraylist called PName2 and PNum2
        * for onQueryTextChange and PName3 and PNum3 for onQueryTextSubmit and then these values on the arraylist of the ITEM class called
        * itemList2 and itemList3*/
        //for onQueryTextChange
        //ignore above
        /*need to clear out PName, PNum, and itemView then run a method that looks into selecting elements of
        * the db that contain a letter or series of letter (Ex: h or hart), need a way to clear recycleviewer
        * and the adapter as well or do I just call them instead, hard to know. Well before the recycleviewer is used
        * I would use the algoritm to seperate the new string into the arraylist (different arraylist
        * from NameList and CompareOnly) and use that for loop that use to get the elements in itemView
        * this time with different arraylist
        *
        *
        * In order to test how this work, I will use a toast statement for both statements in this inner class to see how they work
        * update: can't clear out PName, PNum, and itemView cause of some thing dumb thing where statements like these hate having to use
        * vars from the outside
        * going to try to use PName2, PNum2, and itemview2 to replace the contents of the recyclerview since this time the db can load the
        * data in
        *
        * Old command saved for progress purpose*/

        //declare SearchNameList and SearchComparedOnly
        ArrayList<String> SearchNameList = new ArrayList<>(); //this is used in the searchview as to prevent clearing of NameList
        ArrayList<String> SearchCompareOnly = new ArrayList<>(); //this is used in the searchview as to prevent clearing of CompareOnly

        //declare the other arraylist
        ArrayList<String> PName2 = new ArrayList<>();
        ArrayList<String> PNum2 = new ArrayList<>();
        ArrayList<Item> itemList2 = new ArrayList<>();

        //declare string vars
        String SearchCurrentName;
        String SearchForSQLOnly;

        @Override
        public boolean onQueryTextChange(String newText) {
            itemList.clear();

            if (SearchNameList.isEmpty() == false && SearchCompareOnly.isEmpty() == false && PName2.isEmpty() == false && PNum2.isEmpty() == false)
            {
                SearchNameList.clear();
                SearchCompareOnly.clear();
                PName2.clear();
                PNum.clear();
            }
            //this gets submitted when keyboard is typed
            Log.d("SearchC", newText);

            //newText is gonna be used to in getNameByCharacters(newText)
            String SearchNameSQL = dbHandler.getNameByCharacters(newText);
            Log.d("TestingSQLL", SearchNameSQL);
            SearchCurrentName = "";
            SearchForSQLOnly = "";

            for (int i = 0; i < SearchNameSQL.length(); i++)
            {
                if (i + 1 == SearchNameSQL.length())
                {
                    //SearchCurrentName = SearchCurrentName + SearchNameSQL.substring(i);
                    if (SearchCurrentName.equals("avdmkrrvgbyy"))
                    {
                        SearchCurrentName = "";
                        SearchForSQLOnly = "";
                        break;
                    }
                    else if (SearchNameSQL.substring(i).equals("|"))
                    {
                        SearchNameList.add(SearchCurrentName);
                        SearchCurrentName = "";
                        //SearchForSQLOnly = SearchForSQLOnly + SearchCurrentName.substring(i);
                        SearchForSQLOnly = SearchForSQLOnly + "|";
                        SearchCompareOnly.add(SearchForSQLOnly);
                        SearchForSQLOnly = "";
                        break;
                    }
                }
                else
                {
                    Log.d("NameS", SearchNameSQL.substring(i, i+1));
                    if ((SearchNameSQL.substring(i, i+1)).equals("|"))
                    {
                        //SearchCurrentName = SearchCurrentName + SearchNameSQL.substring(i, i+1);
                        SearchNameList.add(SearchCurrentName);
                        SearchCurrentName = "";
                        SearchForSQLOnly = SearchForSQLOnly + SearchNameSQL.substring(i, i+1);
                        SearchCompareOnly.add(SearchForSQLOnly);
                        SearchForSQLOnly = "";
                        //i++;
                    }
                    else
                    {
                        //SearchCurrentName = SearchCurrentName + SearchNameSQL.substring(i, i+1);
                        //SearchForSQLOnly = SearchForSQLOnly + SearchNameSQL.substring(i, i+1);
                        //compare if the string formed is one of the pivot points
                        if (SearchCurrentName.equals("Dave") || SearchCurrentName.equals("Erick"))
                        {
                            SearchNameList.add(SearchCurrentName);
                            SearchCompareOnly.add(SearchForSQLOnly);
                            SearchCurrentName = "";
                            SearchCurrentName = SearchCurrentName + SearchNameSQL.substring(i, i+1);
                            SearchForSQLOnly = "";
                            SearchForSQLOnly = SearchForSQLOnly + SearchNameSQL.substring(i, i+1);

                        }
                        else
                        {
                            SearchCurrentName = SearchCurrentName + SearchNameSQL.substring(i, i+1);
                            SearchForSQLOnly = SearchForSQLOnly + SearchNameSQL.substring(i, i+1);
                        }
                    }
                }
            }

            for (int o = 0; o < SearchNameList.size(); o++)
            {
                Log.d("ArrayOutput", SearchNameList.get(o));
            }

            for (int u = 0; u < SearchCompareOnly.size(); u++)
            {
                Log.d("ArrayOutput2", SearchCompareOnly.get(u));
            }

            String SpecialCase = "555555550";

            if (SearchNameList.size() > 0)
            {
                for (int i = 0; i < SearchNameList.size(); i++)
                {
                    if (SearchNameList.get(i).equals("avdmkrrvgbyy"))
                    {
                        itemList.add(new Item("avdmkrrvgbyy", SpecialCase));
                    }
                    else
                    {
                        //PName2.add(dbHandler.getName(SearchCompareOnly.get(i)));
                        PName2.add(SearchNameList.get(i));
                        PNum2.add(dbHandler.getPhoneNumber(SearchCompareOnly.get(i)));
                        itemList.add(new Item(PName2.get(i), PNum2.get(i)));
                    }
                }
            }

            //Log.d test shows that for each key input, there is a new recycle viewer made
            myAdapter = new MyRecyclerViewAdapter(R.layout.layout_row, itemList);
            recyclerView.setAdapter(myAdapter);
            return false;
        }

        @Override
        public boolean onQueryTextSubmit(String query) {
            //this gets submitted when enter is clicked
            Log.d("SearchS", query);

            if (PName2.isEmpty() && SearchNameList.isEmpty())
            {
                Log.d("SearchSubTest", "Empty");
            }


            /*how to reapproach this problem, first need to run a comparsion with the parameter query to the elements SearchNameList
            * if any of the words matches to the query then the loop will break and the getPhoneNumber method is used but if there is no match then
            * the like method is used, in order to account for any elements that have those letters. When using the query in the event of having to call
            * getPhoneNumber(), needs to | unless it is the pivot points of Erick or Dave so that it can pull up the data
            * use a boolean called isWord as a means to see if it can be a word or not*/

            Boolean isWord = false;
            String FinalResult; //used for phone numbers
            String NewSQLStr;
            String SQLQuery;

            for (int i = 0; i < SearchNameList.size(); i++)
            {
                if (query.equals(SearchNameList.get(i)) || query.equals("Erick"))
                {
                    isWord = true;
                    Log.d("isTrue", "true");
                    break;
                }
            }

            itemList.clear();

            if (isWord == true)
            {
                SQLQuery = query + "|";

                if (query.equals("Erick"))
                {
                    FinalResult = dbHandler.getPhoneNumber(query);
                    Log.d("FinalRTest", FinalResult);
                }
                else
                {
                    FinalResult = dbHandler.getPhoneNumber(SQLQuery);
                }

                itemList.add(new Item(query, FinalResult));
            }
            else
            {
                NewSQLStr = dbHandler.getNameByCharacters(query);

                SearchNameList.clear();
                SearchCompareOnly.clear();
                PName2.clear();
                PNum.clear();
                SearchCurrentName = "";
                SearchForSQLOnly = "";

                String SearchNameSQL = dbHandler.getNameByCharacters(query);
                Log.d("TestingSQL", SearchNameSQL);
                //avdmkrrvgbyy adds 12 more characters to a string fully

                for (int i = 0; i < NewSQLStr.length(); i++)
                {
                    if (i + 1 == NewSQLStr.length())
                    {
                        if (NewSQLStr.equals("avdmkrrvgbyy") || NewSQLStr.equals("avd"))
                        {
                            SearchCurrentName = "";
                            SearchForSQLOnly = "";
                            break;
                        }
                        else if (NewSQLStr.substring(i).equals("|"))
                        {
                            SearchNameList.add(SearchCurrentName);
                            SearchCurrentName = "";
                            SearchForSQLOnly = SearchForSQLOnly + NewSQLStr.substring(i);
                            SearchCompareOnly.add(SearchForSQLOnly);
                            SearchForSQLOnly = "";
                            break;
                        }
                    }
                    else
                    {
                        if (NewSQLStr.substring(i, i + 1).equals("|"))
                        {
                            SearchNameList.add(SearchCurrentName);
                            SearchCurrentName = "";
                            SearchForSQLOnly = SearchForSQLOnly + NewSQLStr.substring(i, i+1);
                            SearchCompareOnly.add(SearchForSQLOnly);
                            SearchForSQLOnly = "";
                        }
                        else
                        {
                            //SearchCurrentName = SearchCurrentName + NewSQLStr.substring(i, i+1);
                            //SearchForSQLOnly = SearchForSQLOnly + NewSQLStr.substring(i, i+1);

                            //compare if the string formed is one of the pivot points
                            if (SearchCurrentName.equals("Dave") || SearchCurrentName.equals("Erick"))
                            {
                                SearchNameList.add(SearchCurrentName);
                                SearchCompareOnly.add(SearchForSQLOnly);
                                SearchCurrentName = "";
                                SearchCurrentName = SearchCurrentName + NewSQLStr.substring(i, i+1);
                                SearchForSQLOnly = "";
                                SearchForSQLOnly = SearchForSQLOnly + NewSQLStr.substring(i, i+1);
                            }
                            else
                            {
                                SearchCurrentName = SearchCurrentName + NewSQLStr.substring(i, i+1);
                                SearchForSQLOnly = SearchForSQLOnly + NewSQLStr.substring(i, i+1);
                            }
                        }
                    }

                }

                if (SearchNameList.size() > 0)
                {
                    for (int i = 0; i < SearchNameList.size(); i++)
                    {
                        if (SearchNameList.get(i).equals("avdmkrrvgbyy") || NewSQLStr.equals("avd"))
                        {
                            break;
                        }
                        else
                        {
                            //PName2.add(dbHandler.getName(SearchCompareOnly.get(i)));
                            PName2.add(SearchNameList.get(i));
                            PNum2.add(dbHandler.getPhoneNumber(SearchCompareOnly.get(i)));
                            itemList.add(new Item(PName2.get(i), PNum2.get(i)));
                        }
                    }
                }

            }

            myAdapter = new MyRecyclerViewAdapter(R.layout.layout_row, itemList);
            recyclerView.setAdapter(myAdapter);
            return true;
        }
    });

        myAdapter = new MyRecyclerViewAdapter(R.layout.layout_row, itemList);
        recyclerView.setAdapter(myAdapter);

    }
}