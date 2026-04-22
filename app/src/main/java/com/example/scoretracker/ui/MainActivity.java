package com.example.scoretracker.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.scoretracker.R;
import com.example.scoretracker.model.Player;
import com.example.scoretracker.viewmodel.ScoreViewModel;

public class MainActivity extends AppCompatActivity {
    private TextView txtPlayerName;
    private TextView txtScore;
    private Button btnAddScore;

    private ScoreViewModel scoreViewModel;
    private Player player;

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

        txtPlayerName = findViewById(R.id.txtPlayerName);
        txtScore = findViewById(R.id.txtScore);
        btnAddScore = findViewById(R.id.btnAddScore);

        player = new Player("DAT");
        txtPlayerName.setText(player.getName());

        //khởi tạo ViewModel (tự động giữ lại ViewModel này khi xoay màn hình)
        scoreViewModel = new ViewModelProvider(this).get(ScoreViewModel.class);

        //lắng nghe sự thay đổi của State từ ViewModel
        scoreViewModel.getScore().observe(this, score -> {
            txtScore.setText("Point: " + score);
        });

        btnAddScore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                scoreViewModel.incrementScore();
            }
        });
    }
}