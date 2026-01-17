package edu.wschina.s001.utils;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import java.util.ArrayList;

import edu.wschina.s001.FilmListActivity;
import edu.wschina.s001.R;
import edu.wschina.s001.bean.FilmListItem;

public class MyListViewAdapter extends RecyclerView.Adapter<MyViewHolder> {

    ArrayList<FilmListItem> list = new ArrayList<>();
    Context mContext;

    public MyListViewAdapter(ArrayList<FilmListItem> list, Context mContext) {
        this.list = list;
        this.mContext = mContext;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.filmlistlayout,parent,false);
        MyViewHolder viewHolder =new MyViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        FilmListItem item = list.get(position);
        Log.d("position!!!", "onBindViewHolder: "+position);
        holder.name.setText(item.getName());
        holder.score.setText(item.getScore());
        holder.img.setImageResource(item.getImg());
        holder.btn.setText("售票");
        holder.btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(mContext, "售票", Toast.LENGTH_SHORT).show();

            }
        });

    }

    @Override
    public int getItemCount() {
        Log.d("count()???", "getItemCount: "+list.size());
        return list.size();
    }
}
class MyViewHolder extends RecyclerView.ViewHolder{

    ImageView img;
    TextView name,score;
    Button btn;

    public MyViewHolder(View itemView) {
        super(itemView);
        img = itemView.findViewById(R.id.filmImg);
        name = itemView.findViewById(R.id.filmName);
        score = itemView.findViewById(R.id.filmScore);
        btn = itemView.findViewById(R.id.buyFilmBtn);
    }
}
