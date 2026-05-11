package com.example.forca_integrado;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TelaCadastro extends AppCompatActivity implements View.OnClickListener, RadioGroup.OnCheckedChangeListener {

    private EditText textoDaPalavra;
    private Button btnCadastrar, btnLister;
    private RadioGroup grupo;
    private String categoriaSelecionada, palavra;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cadastro);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        textoDaPalavra = findViewById(R.id.textPalavra);
        btnCadastrar = findViewById(R.id.button2);
        btnCadastrar.setOnClickListener(this);
        btnLister = findViewById(R.id.button3);
        btnLister.setOnClickListener(this);
        grupo = findViewById(R.id.id_group);
        grupo.setOnCheckedChangeListener(this);

        b1 = findViewById(R.id.button5);
        b1.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if (view == btnCadastrar){

        }
         if (view == btnLister){

         }
    }

    @Override
    public void onCheckedChanged(@NonNull RadioGroup radioGroup, int i) {
        if (radioGroup == grupo){
            RadioButton temporario = findViewById(i);
            Toast.makeText(TelaCadastro.this, temporario.getText().toString(),Toast.LENGTH_SHORT).show();
        }

    }
}