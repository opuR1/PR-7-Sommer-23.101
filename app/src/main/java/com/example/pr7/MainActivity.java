package com.example.pr7;

import android.os.Bundle;

import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextName;
    private EditText editTextLastName;
    private Button buttonRegister;
    private CheckBox checkBoxAgree;


    public static final String EXTRA_NAME = "com.example.pr72.EXTRA_NAME";
    public static final String EXTRA_LAST_NAME = "com.example.pr72.EXTRA_LAST_NAME";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        editTextName = findViewById(R.id.editTextName);
        editTextLastName = findViewById(R.id.editTextLastName);
        buttonRegister = findViewById(R.id.buttonRegister);
        checkBoxAgree = findViewById(R.id.checkBoxAgree);


        checkBoxAgree.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                checkFormValidity();
            }
        });

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                checkFormValidity();
            }
        };

        editTextName.addTextChangedListener(textWatcher);
        editTextLastName.addTextChangedListener(textWatcher);

        buttonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Проверка согласия уже не нужна, так как кнопка неактивна без него,
                // но для надежности можно оставить проверку полей ввода
                if (!editTextName.getText().toString().trim().isEmpty() &&
                        !editTextLastName.getText().toString().trim().isEmpty()) {
                    registerUser();
                } else {
                    Toast.makeText(MainActivity.this, "Пожалуйста, заполните Имя и Фамилию", Toast.LENGTH_SHORT).show();
                }
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void checkFormValidity() {
        String name = editTextName.getText().toString().trim();
        String lastName = editTextLastName.getText().toString().trim();
        boolean agreed = checkBoxAgree.isChecked();


        boolean isValid = !name.isEmpty() && !lastName.isEmpty() && agreed;
        buttonRegister.setEnabled(isValid);
    }

    private void registerUser() {
        String name = editTextName.getText().toString().trim();
        String lastName = editTextLastName.getText().toString().trim();


        Intent intent = new Intent(MainActivity.this, SecondActivity.class);
        intent.putExtra(EXTRA_NAME, name);
        intent.putExtra(EXTRA_LAST_NAME, lastName);
        startActivity(intent);
    }
}