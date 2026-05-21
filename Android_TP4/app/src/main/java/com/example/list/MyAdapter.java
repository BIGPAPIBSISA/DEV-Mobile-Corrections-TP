package com.example.list;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class MyAdapter extends ArrayAdapter {

    Activity context;
    ArrayList<Double> Students;
    public MyAdapter(Activity context, List<Double> lst) {
        super(context, R.layout.notecell,lst);
        this.context = context;
        this.Students = (ArrayList<Double>) lst;
    }


    @Override
    public View getView(int position,  View convertView,  ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View element = inflater.inflate(R.layout.notecell,null);

        TextView textView = (TextView) element.findViewById(R.id.text);
        ImageView smile = (ImageView) element.findViewById(R.id.smile);

        Double note = Students.get(position);
        if (note >=10){
            smile.setImageResource(R.drawable.pass);
        }else{
            smile.setImageResource(R.drawable.faill);
        }

        textView.setText(""+Students.get(position));

        return  element;
    }
}
