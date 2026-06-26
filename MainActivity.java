package com.example.fbloginpage;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button reg =findViewById(R.id.reg);
        reg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent( MainActivity.this,registeractivity.class);
                startActivity(intent);
            }
        });
        EditText Username=findViewById(R.id.Username);
        EditText Password=findViewById(R.id.Password);
        Button btnRefresh=findViewById(R.id.btnRefresh);
        btnRefresh.setOnClickListener(V->{
            Username.setText("");
            Password.setText("");
                                      });
    }
}
