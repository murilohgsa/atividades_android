package com.ifsc.projetolayout;

import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ActivitytelaProgramatica extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Cria um LinearLayout
        LinearLayout linearLayout = new LinearLayout(this);

        //Orientação vertical
        linearLayout.setOrientation(LinearLayout.VERTICAL);
        //Alinhamento centralizado com gravity
        linearLayout.setGravity(Gravity.CENTER);

        //Cria textView
        TextView textView = new TextView(this);
        textView.setText("Olá mundo");


        //Cria Botão
        Button botao = new Button(this);
        botao.setText("Clique aqui");

        //Uso de Linear Layout e Layout Params
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.MATCH_PARENT
        );
        linearLayout.setLayoutParams(layoutParams);

        //Adiçao das Views ao ViewGroup
        linearLayout.addView(textView);
        linearLayout.addView(botao);

        //Defiçao da interface
        setContentView(linearLayout);


    }
}