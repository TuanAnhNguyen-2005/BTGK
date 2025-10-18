package com.example.btgk;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText edtHieght , edtWeight;
    Button btnTinh;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        edtHieght = findViewById(R.id.edtHieght);
        edtHieght = findViewById(R.id.edtWeight);
        btnTinh = findViewById(R.id.btnTinh);

        btnTinh.setOnClickListener(new )
        });
    }
}