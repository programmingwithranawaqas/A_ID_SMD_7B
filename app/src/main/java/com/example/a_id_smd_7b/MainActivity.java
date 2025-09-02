package com.example.a_id_smd_7b;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    // hooks
    TextInputEditText tietID;
    Button btnCancel, btnSubmit;
    TextView tvResult;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();

        btnSubmit.setOnClickListener((v)->{
            String id = tietID.getText().toString().trim();
            if(TextUtils.isEmpty(id) || id.length()!=13)
            {
               // tietID.setError("Invalid input of id");
                Toast.makeText(this, "Invalid Input", Toast.LENGTH_SHORT).show();
                return;
            }

            String dobStr = id.substring(0, 6);
            String year = (Integer.parseInt(dobStr.substring(0, 2))>25)? "19"+dobStr.substring(0, 2):"20"+dobStr.substring(0, 2);
            String []months = {"","January", "Feb", "March", "April"};

            String text = "Date of Birth : "+dobStr.substring(4, 6)+" "+months[Integer.parseInt(dobStr.substring(2, 4))]+" "+year+"\n";
            text += "Gender : "+ ((Integer.parseInt(id.substring(6, 10))<5000)? "Female":"Male")+"\n";
            text += "Citizenship : ";
            if(id.charAt(10)=='0')
                text+= "SA Citizen\n";
            else if(id.charAt(10)=='1')
                text+= "Permanent Resident\n";
            else
            {
                tietID.setError("Invalid Resident ID");
                return;
            }

            text += "Validity : "+((id.charAt(12)=='0')?"Invalid":"Valid");

            tvResult.setText(text);

        });

    }

    private void init()
    {
        tietID = findViewById(R.id.tietID);
        btnCancel = findViewById(R.id.btnCancel);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvResult = findViewById(R.id.tvResult);
    }
}