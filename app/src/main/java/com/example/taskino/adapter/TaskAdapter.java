package com.example.taskino.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskino.R;
import com.example.taskino.data.AppDatabase;
import com.example.taskino.model.Task;

import java.util.List;


import android.widget.Button;
import android.app.Activity;
import android.content.Context;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    AppDatabase db;

    List<Task> taskList;

    public TaskAdapter(Context context, List<Task> taskList) {
        this.taskList = taskList;
        db = AppDatabase.getInstance(context);
    }


    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);

    }


    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = taskList.get(position);

        holder.txtTitle.setText(task.title);
        holder.txtDesc.setText(task.description);

        holder.btnDelete.setOnClickListener(v -> {

            int pos = holder.getBindingAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;

            new Thread(() -> {
                db.taskDao().delete(task);

                v.post(() -> {
                    taskList.remove(pos);
                    notifyItemRemoved(pos);
                });

            }).start();
        });



    }


    @Override
    public int getItemCount() {
        return taskList.size();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {

        TextView txtTitle, txtDesc;
        Button btnDelete;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTitle = itemView.findViewById(R.id.txtTitle);
            txtDesc = itemView.findViewById(R.id.txtDesc);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }

}
