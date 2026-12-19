package com.example.studentcounter;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    EditText etName, etSection;
    Button btnSave, btnView;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etSection = findViewById(R.id.etSection);
        btnSave = findViewById(R.id.btnSave);
        btnView = findViewById(R.id.btnView);
        db = FirebaseFirestore.getInstance();

        btnSave.setOnClickListener(v -> saveStudent());
        btnView.setOnClickListener(v -> startActivity(new Intent(this, StudentListActivity.class)));
    }

    void saveStudent() {
        String name = etName.getText().toString().trim();
        String section = etSection.getText().toString().trim();

        if (name.isEmpty() || section.isEmpty()) {
            Toast.makeText(this, "Please enter both name and section", Toast.LENGTH_SHORT).show();
            return;
        }

        DocumentReference counterRef = db.collection("counters").document("students");

        // Student and counter are saved together. If the save fails, the counter does not change.
        db.runTransaction(transaction -> {
            DocumentSnapshot counter = transaction.get(counterRef);
            long number = 1;
            if (counter.exists()) {
                number = counter.getLong("next");
            }
            String id = String.format(Locale.US, "Student-%02d", number);

            Map<String, Object> student = new HashMap<>();
            student.put("name", name);
            student.put("section", section);

            Map<String, Object> newCounter = new HashMap<>();
            newCounter.put("next", number + 1);

            transaction.set(db.collection("students").document(id), student);
            transaction.set(counterRef, newCounter);
            return id;
        }).addOnSuccessListener(id -> {
            Toast.makeText(this, "Saved as " + id, Toast.LENGTH_SHORT).show();
            etName.setText("");
            etSection.setText("");
        }).addOnFailureListener(e ->
            Toast.makeText(this, "Student not saved. Please try again.", Toast.LENGTH_SHORT).show());
    }
}
