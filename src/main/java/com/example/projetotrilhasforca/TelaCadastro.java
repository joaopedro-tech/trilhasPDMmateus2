package com.example.projetotrilhasforca;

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

import java.util.ArrayList;

public class TelaCadastro extends AppCompatActivity implements View.OnClickListener{

    private Button btnCadastrar, btnListar;

    private EditText caixaPalavra;

    private RadioGroup grupo;
    private String categoriaSelecionada, palavraDigitada;

    private BD bd;

    public boolean verificar = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_cadastro);

        btnCadastrar = findViewById(R.id.button27);
        btnCadastrar.setOnClickListener(this);
        btnListar = findViewById(R.id.button29);
        btnListar.setOnClickListener(this);
        caixaPalavra = findViewById(R.id.editTextText4);
        categoriaSelecionada = "Objeto Escolar";
        grupo = findViewById(R.id.id_group);
        grupo.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup group, int i) {


                if(group == grupo){
                    if(i == R.id.radioButton){

                        categoriaSelecionada = "Objeto Escolar";
                        verificar = true;
                    }
                    if ((i == R.id.radioButton2)){

                        categoriaSelecionada = "Eletrodoméstico";
                        verificar = true;
                    }
                    if ((i == R.id.radioButton3)){

                        categoriaSelecionada = "Esporte";
                        verificar = true;
                    }
                    if ((i == R.id.radioButton4)){

                        categoriaSelecionada = "Ferramentas";
                        verificar = true;
                    }
                    if ((i == R.id.radioButton5)){

                        categoriaSelecionada = "Frutas";
                        verificar = true;
                    }


                }

            }
        });
        bd = new BD(TelaCadastro.this);


    }



    @Override
    public void onClick(View v) {
        if(v == btnCadastrar){
            if(caixaPalavra == null && verificar == false){

                


            }else{
                palavraDigitada = caixaPalavra.getText().toString();
                Palavra p = new Palavra();
                p.setNome(palavraDigitada);
                p.setCategoria(categoriaSelecionada);
                bd.salvarPalavra(p);
            }

            Toast.makeText(this,"Salvo!", Toast.LENGTH_SHORT).show();

        }
        if(v == btnListar){
            ArrayList<Palavra> lista = new ArrayList<Palavra>();
            lista = bd.listaPalavras();
            String stringao = new String();
            for(int i = 0; i < lista.size();i++){
                stringao += lista.get(i).getNome() + "|" + lista.get(i).getCategoria();
            }

            Toast.makeText(this, stringao, Toast.LENGTH_LONG).show();

        }

    }
}