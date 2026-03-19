package com.example.listaplanetas;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemClickListener {
    private ListView listView;
    private MyAdapter myAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        listView = findViewById(R.id.listViewItens);
        // inicializando o my adapter, ele pede o contexto e a origem dos dados no caso (Main Activity/Repositorio
        myAdapter = new MyAdapter(MainActivity.this,Repositorio.obterItens());
        listView.setAdapter(myAdapter);

        listView.setOnItemClickListener(MainActivity.this);

    }
    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        ItemLista item = (ItemLista) parent.getItemAtPosition(position);
        Toast.makeText(this, item.toString(), Toast.LENGTH_SHORT).show();

        if(item.getNome() == "Terra"){
            Intent intent = new Intent(MainActivity.this, Terra.class);
            startActivity(intent);
        } else if (item.getNome() == "Venus") {
            Intent intent = new Intent(MainActivity.this,Venus.class);
            startActivity(intent);

        }else if (item.getNome() == "Saturno") {
            Intent intent = new Intent(MainActivity.this,Saturno.class);
            startActivity(intent);

        }else if (item.getNome() == "Marte") {
            Intent intent = new Intent(MainActivity.this,Marte.class);
            startActivity(intent);

        }else if (item.getNome() == "Jupiter") {
            Intent intent = new Intent(MainActivity.this,Jupiter.class);
            startActivity(intent);

        }else if (item.getNome() == "Mercurio") {
            Intent intent = new Intent(MainActivity.this,Mercurio.class);
            startActivity(intent);

        }else if (item.getNome() == "Netuno") {
            Intent intent = new Intent(MainActivity.this, Netuno.class);
            startActivity(intent);

        }else if (item.getNome() == "Urano") {
            Intent intent = new Intent(MainActivity.this,Urano.class);
            startActivity(intent);

        }

    }

}//class


