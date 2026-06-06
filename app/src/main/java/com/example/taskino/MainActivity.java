
package com.example.taskino;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.taskino.adapter.TaskAdapter;
import com.example.taskino.data.AppDatabase;
import com.example.taskino.model.Task;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;


public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    TaskAdapter adapter;
    List<Task> taskList;

    EditText edtTitle, edtDesc;
    Button btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtTitle = findViewById(R.id.edtTitle);
        edtDesc = findViewById(R.id.edtDesc);
        btnAdd = findViewById(R.id.btnAdd);

        AppDatabase db = AppDatabase.getInstance(this);

        recyclerView = findViewById(R.id.recyclerTasks);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        taskList = new ArrayList<>();
        adapter = new TaskAdapter(this, taskList);
        recyclerView.setAdapter(adapter);


        new Thread(() -> {
            List<Task> initialList = db.taskDao().getAllTasks();
            runOnUiThread(() -> {
                taskList.addAll(initialList);
                adapter.notifyDataSetChanged();
            });
        }).start();

        btnAdd.setOnClickListener(v -> {

            String title = edtTitle.getText().toString().trim();
            String desc = edtDesc.getText().toString().trim();

            if (title.isEmpty()) {
                edtTitle.setError("عنوان را وارد کنید");
                return;
            }

            Task task = new Task(title, desc, System.currentTimeMillis());

            new Thread(() -> {
                db.taskDao().insert(task);
                List<Task> newList = db.taskDao().getAllTasks();

                runOnUiThread(() -> {
                    taskList.clear();
                    taskList.addAll(newList);
                    adapter.notifyDataSetChanged();

                    edtTitle.setText("");
                    edtDesc.setText("");

                    Toast.makeText(MainActivity.this,
                            "کار با موفقیت اضافه شد",
                            Toast.LENGTH_SHORT).show();
                });
            }).start();
        });
    }

}


