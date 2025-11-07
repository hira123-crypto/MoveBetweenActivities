package com.example.multipleactivities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    Button btn3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main2), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            btn3 = findViewById(R.id.btn3);

            btn3.setOnClickListener(v1 -> {
                Intent i = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(i);
            });

            Log.d("Message", "Second Activity onCreate called");
            return insets;
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d("Message", "Second Activity onStart called");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d("Message", "Second Activity onResume called");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("Message", "Second Activity onPause called");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("Message", "Second Activity onStop called");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("Message", "Second Activity onDestroy called");
    }
}
