package br.facens.aula03;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.lang.reflect.Array;

public class activity4 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_4);

        Spinner spinner = findViewById(R.id.spinner);
        Button btnCheck = findViewById(R.id.btnCheck);

        ArrayAdapter<CharSequence>adapter = ArrayAdapter.createFromResource(
                this, R.array.opcoes_spinner, android.R.layout.simple_spinner_item);

        spinner.setAdapter(adapter);

        btnCheck.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                String opcaoSelecionada = spinner.getSelectedItem().toString();
                Toast.makeText(activity4.this, "Selecionado:" + opcaoSelecionada, Toast.LENGTH_SHORT).show();
            }
        });
    }

}