package com.example.listaplanetas;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class MyAdapter extends BaseAdapter {
    private LayoutInflater inflater;

    public MyAdapter(Context context, List<ItemLista> dados) {
        inflater = LayoutInflater.from(context);
        this.dados = dados;
    }

    private List<ItemLista> dados;
    @Override
    //contador que retorna o tamanho da lista
    public int getCount() {
        return dados.size();
    }

    @Override
    //object = seu objeto de referencia |-> ItemLista
    public ItemLista getItem(int position) {
        //retorna dados, a partir do index especifico
        return dados.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if(convertView == null){
            //devolve a view baseada no xml item_lista e vai inicializar no heap tbm
            // permitindo fazer a inicialzaçao dos outros objetos

            convertView = inflater.inflate(R.layout.item_lista,parent,false);

        }
        //recebe o item a partir do index especifico lade cima ^
        ItemLista item = getItem(position);
        //aqui ja cria no heap os objetos passados no item_lista e seta os atributos especificos
        TextView textView = convertView.findViewById(R.id.textoViewItem);
        textView.setText(item.getNome());
        ImageView imageView = convertView.findViewById(R.id.imagemViewItem);
        imageView.setImageResource(item.getImagem());

        return convertView;

    }
}
