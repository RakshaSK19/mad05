package com.example.signup;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.regex.Pattern;

public class MainActivity extends AppCompatActivity {

    EditText username, pwd;
    Button signup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username = findViewById(R.id.username);
        pwd = findViewById(R.id.password);
        signup = findViewById(R.id.signup);

        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String email = username.getText().toString().trim();
                String userpwd = pwd.getText().toString();

                if (email.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Username cannot be empty",
                            Toast.LENGTH_LONG).show();
                    return;
                }

                if (!isvalidPassword(userpwd)) {
                    Toast.makeText(MainActivity.this,
                            "Invalid Password",
                            Toast.LENGTH_LONG).show();
                    return;
                }

                // Transfer data using Bundle
                Bundle bundle = new Bundle();
                bundle.putString("email", email);
                bundle.putString("userpwd", userpwd);

                Intent intent = new Intent(
                        MainActivity.this, Signin.class);

                intent.putExtras(bundle);

                startActivity(intent);
            }
        });
    }

    // Password validation
    private boolean isvalidPassword(String userpwd) {

        Pattern lowercase = Pattern.compile(".*[a-z].*");
        Pattern uppercase = Pattern.compile(".*[A-Z].*");
        Pattern number = Pattern.compile(".*[0-9].*");
        Pattern special = Pattern.compile(".*[^a-zA-Z0-9].*");

        if (userpwd.length() < 8) {
            return false;
        }

        if (!lowercase.matcher(userpwd).matches()) {
            return false;
        }

        if (!uppercase.matcher(userpwd).matches()) {
            return false;
        }

        if (!number.matcher(userpwd).matches()) {
            return false;
        }

        if (!special.matcher(userpwd).matches()) {
            return false;
        }

        return true;
    }
}
