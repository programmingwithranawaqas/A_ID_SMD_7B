package com.example.a_id_smd_7b;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

public class TaskCreator extends AppCompatActivity {

    // hooks
    FloatingActionButton fabAddTask;
    TextView tvTaskData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_task_creator);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        fabAddTask = findViewById(R.id.fabAddTask);
        tvTaskData = findViewById(R.id.tvTaskData);


        fabAddTask.setOnClickListener((v)->{

            View dialogView = LayoutInflater.from(this).inflate(R.layout.task_dialog_design, null);

            Button btnSave, btnCancel;
            TextInputEditText ettitle, etdesc;
            btnSave = dialogView.findViewById(R.id.btnSave);
            btnCancel = dialogView.findViewById(R.id.btnCancel);
            ettitle = dialogView.findViewById(R.id.tietTitle);
            etdesc = dialogView.findViewById(R.id.tietDesc);

            AlertDialog.Builder builder = new AlertDialog.Builder(this)
                    .setTitle("Confirmation")
                    .setView(dialogView);

           AlertDialog dialog = builder.create();
           dialog.show();

            btnSave.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    tvTaskData.setText(ettitle.getText().toString()+"\n"+etdesc.getText().toString());
                    dialog.dismiss();
                }
            });

            btnCancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                }
            });

        });

    }
}