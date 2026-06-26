package com.example.fbloginpage;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class registeractivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registeractivity);
        Button btnFacebook=findViewById(R.id.btnFacebook);
        btnFacebook.setOnClickListener(V ->{
            Intent intent=new Intent(registeractivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

    }
}
