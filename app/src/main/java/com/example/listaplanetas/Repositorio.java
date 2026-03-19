package com.example.listaplanetas;


import java.util.ArrayList;
import java.util.List;

public class Repositorio {
    public static List<ItemLista> obterItens(){
        List<ItemLista> dados = new ArrayList<>();

        dados.add(new ItemLista(R.drawable.earth,"Terra"));
        dados.add(new ItemLista(R.drawable.mars,"Marte"));
        dados.add(new ItemLista(R.drawable.venus,"Venus"));
        dados.add(new ItemLista(R.drawable.saturn,"Saturno"));
        dados.add(new ItemLista(R.drawable.netuno,"Netuno"));
        dados.add(new ItemLista(R.drawable.mercury,"Mercurio"));
        dados.add(new ItemLista(R.drawable.urano,"Urano"));
        dados.add(new ItemLista(R.drawable.jupiter,"Jupiter"));

        return dados;
    }
}
