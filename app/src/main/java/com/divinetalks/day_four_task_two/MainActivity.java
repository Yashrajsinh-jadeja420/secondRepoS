package com.divinetalks.day_four_task_two;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {


    RadioGroup radioGender;
    Button btnSubmit,btnClear;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        radioGender=findViewById(R.id.radioGender);
        btnSubmit=findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedId=radioGender.getCheckedRadioButtonId();
                if (selectedId == -1) {
                    Toast.makeText(MainActivity.this, "Please Select Gender", Toast.LENGTH_SHORT).show();

                }
                else
                {
                    RadioButton radioButton=findViewById(selectedId);
                    String gender=radioButton.getText().toString();
                    Toast.makeText(MainActivity.this,"Selected Gender Is " + gender,Toast.LENGTH_SHORT).show();



                }
            }
        });



    }
}