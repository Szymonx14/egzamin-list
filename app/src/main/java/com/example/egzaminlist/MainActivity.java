package com.example.egzaminlist;

import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ListView listView;
    private ArrayList<Todo> rzeczyDoZrobienia;
    private ArrayAdapter<Todo> arrayAdapter;

    private Button button;
    private EditText editText;
    private Spinner spinner;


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


        listView = findViewById(R.id.listView);
        button = findViewById(R.id.button3);
        editText = findViewById(R.id.editTextText3);
        spinner = findViewById(R.id.spinner);

        rzeczyDoZrobienia = new ArrayList<>();
        rzeczyDoZrobienia.add(new Todo("Wyjscie do kina", (byte)1));
        rzeczyDoZrobienia.add(new Todo("nauczyc sie robienia list w moblilnej",(byte)2));
        rzeczyDoZrobienia.add(new Todo("po,yslec cieplo o projekcie",(byte)0));


        arrayAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                rzeczyDoZrobienia);

        listView.setAdapter(arrayAdapter);
    //dst - dzialajacy listyview
    //db - dodanie elementu do listy
        button.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String rzeczDoZrobienia = editText.getText().toString();
                        byte priorytetRzeczy = (byte)spinner.getSelectedItemPosition();
                        rzeczyDoZrobienia.add(new Todo(rzeczDoZrobienia, priorytetRzeczy));
                        arrayAdapter.notifyDataSetChanged();
                        editText.setText("");
                    }
                }
        );
        
        //bdb - nacisniecie elementu listy i przekreslenie czy cos
        listView.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        view.setBackgroundColor(Color.GRAY);
                        TextView textView = (TextView) view;
                        if(rzeczyDoZrobienia.get(i).isCzyWykonane()){
                            textView.setPaintFlags(Paint.ANTI_ALIAS_FLAG);
                        }else{
                            textView.setPaintFlags(Paint.STRIKE_THRU_TEXT_FLAG);
                            rzeczyDoZrobienia.get(i).setCzyWykonane(true);
                        }
                    }
                }
        );

        listView.setOnItemLongClickListener(
                new AdapterView.OnItemLongClickListener() {
                    @Override
                    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                        rzeczyDoZrobienia.remove(i);
                        arrayAdapter.notifyDataSetChanged();
                        return false;
                    }
                }
        );
    }

}