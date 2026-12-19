package com.example.studentcounter;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Source;

import java.util.ArrayList;

public class StudentListActivity extends AppCompatActivity {

    TextView tvMessage;
    ListView listStudents;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_list);

        tvMessage = findViewById(R.id.tvMessage);
        listStudents = findViewById(R.id.listStudents);

        // Source.SERVER reads from the internet, so we get an error when offline
        FirebaseFirestore.getInstance().collection("students").get(Source.SERVER)
                .addOnSuccessListener(result -> {
                    if (result.isEmpty()) {
                        tvMessage.setText("No students saved yet");
                        return;
                    }

                    ArrayList<String> students = new ArrayList<>();
                    for (DocumentSnapshot doc : result) {
                        students.add(doc.getId()
                                + "\nName: " + doc.getString("name")
                                + "\nSection: " + doc.getString("section"));
                    }
                    tvMessage.setText("Saved students");
                    listStudents.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, students));
                })
                .addOnFailureListener(e -> tvMessage.setText("Could not load students. Please try again."));
    }
}
