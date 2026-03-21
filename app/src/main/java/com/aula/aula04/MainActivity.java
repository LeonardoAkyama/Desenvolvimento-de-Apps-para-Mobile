package com.aula.aula04;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        final Button button = (Button) findViewById(R.id.botaoOK);
        button.setOnClickListener(new Button.OnClickListener(){

            public void onClick(View v){
                EditText campoEndereco = (EditText) findViewById(R.id.campoEndereco);
                String endereco = campoEndereco.getText().toString();
                Uri uri = Uri.parse(endereco);
                Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                startActivity(intent);
            }
        });

        final Button botao = (Button) findViewById(R.id.buttonStatic);
        botao.setOnClickListener(new Button.OnClickListener(){

            public void onClick(View v){
                Uri uriGeo = Uri.parse("geo:0, 0?q=Floriano+Peixoto, Curitiba");
                Intent i = new Intent(Intent.ACTION_VIEW, uriGeo);
                startActivity(i);
            }

        });




    }
}