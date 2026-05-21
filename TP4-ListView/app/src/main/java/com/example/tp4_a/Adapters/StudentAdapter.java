package com.example.tp4_a.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;


import com.example.tp4_a.R;

import java.util.ArrayList;

public class StudentAdapter extends BaseAdapter {

    Context context;
    ArrayList<Double> grades;
    String[] subjects = {
            "Android","Big Data","Angular","UX","Databases","C++"
    };

    public StudentAdapter(Context context, ArrayList<Double> grades) {
        this.context = context;
        this.grades = grades;
    }

    @Override
    public int getCount() {
        return grades.size();
    }

    @Override
    public Object getItem(int i) {
        return grades.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null){
            view = LayoutInflater.from(context).inflate(R.layout.item_grade,viewGroup,false);
        }

        ImageView img = view.findViewById(R.id.item_image);
        TextView txt = view.findViewById(R.id.text_grade);

        double grade = grades.get(i);
        txt.setText(subjects[i]+" : "+grade);

        if (grade>= 10){
            img.setImageResource(R.drawable.happiness);
        }else{
            img.setImageResource(R.drawable.sad);

        }

        return view;
    }
}
