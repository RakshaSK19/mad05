package com.example.signup;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Signin extends AppCompatActivity {

    EditText eusername, epwd;
    Button login;

    int count = 0;

    String regemail, regpwd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signin);

        eusername = findViewById(R.id.username);
        epwd = findViewById(R.id.password);
        login = findViewById(R.id.login);

        // Receive data using Bundle
        Bundle bundle = getIntent().getExtras();

        if (bundle != null) {
            regemail = bundle.getString("email");
            regpwd = bundle.getString("userpwd");
        }

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String newemail =
                        eusername.getText().toString().trim();

                String newpwd =
                        epwd.getText().toString();

                if (regemail.equals(newemail)
                        && regpwd.equals(newpwd)) {

                    Toast.makeText(Signin.this,
                            "Login Successful",
                            Toast.LENGTH_LONG).show();

                    Intent intent = new Intent(
                            Signin.this, Welcome.class);

                    startActivity(intent);

                } else {

                    count++;

                    if (count == 1) {

                        Toast.makeText(Signin.this,
                                "Login Failed",
                                Toast.LENGTH_LONG).show();

                    } else if (count == 2) {

                        Toast.makeText(Signin.this,
                                "Failed Login Attempts",
                                Toast.LENGTH_LONG).show();

                        login.setEnabled(false);
                    }
                }
            }
        });
    }
}
