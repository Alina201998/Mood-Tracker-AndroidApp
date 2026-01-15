package com.example.moodtrackerapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.content.Context;
import android.widget.Button;



import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;


public class MoodAdapter extends RecyclerView.Adapter<MoodAdapter.MyViewHolder> {

    ArrayList<Mood> moodList;                                                               // list that stores all the data from DB
    MoodDBHelper dbHelper;

    // constructor
    public MoodAdapter(Context context, ArrayList<Mood> moodList) {
        this.moodList = moodList;
        dbHelper = new MoodDBHelper(context);                                                           // to delete from DB
    }


    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {                  //Create a row on screen

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.mood_row, parent, false);

        return new MyViewHolder(view);
    }

    // puts data into the row (date, note, emoji)
    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        Mood current = moodList.get(position);

        holder.txtDate.setText(current.getDate());                // put data into the row
        holder.txtNote.setText(current.getNote());

        String mood = current.getMood();                             // emoji

        if (mood.equals("happy")) {
            holder.imgEmoji.setImageResource(R.drawable.happy);
        } else if (mood.equals("good")) {
            holder.imgEmoji.setImageResource(R.drawable.good);
        } else if (mood.equals("ok")) {
            holder.imgEmoji.setImageResource(R.drawable.ok);
        } else if (mood.equals("sad")) {
            holder.imgEmoji.setImageResource(R.drawable.sad);
        } else if (mood.equals("angry")) {
            holder.imgEmoji.setImageResource(R.drawable.angry);

        }

        // DELETE BUTTON
        holder.btnDelete.setOnClickListener(v -> {

            // delete record from DB using its ID
            dbHelper.deleteMood(current.getId());

            // remove item from list
            moodList.remove(position);

            // update RecyclerView visually
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, moodList.size());
        });
    }

    // how many rows to show
    @Override
    public int getItemCount() {
        return moodList.size();
    }


    static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView txtDate, txtNote;
        ImageView imgEmoji;
        Button btnDelete;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);


            // connecting row XML with Java
            txtDate = itemView.findViewById(R.id.txtDate);
            txtNote = itemView.findViewById(R.id.txtNote);
            imgEmoji = itemView.findViewById(R.id.imgEmoji);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}