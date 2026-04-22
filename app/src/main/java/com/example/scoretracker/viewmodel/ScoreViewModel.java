package com.example.scoretracker.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;

public class ScoreViewModel extends ViewModel {
    private final SavedStateHandle savedStateHandle;
    private static final String KEY_SCORE = "player_score";
    public ScoreViewModel(SavedStateHandle savedStateHandle){
        this.savedStateHandle = savedStateHandle;
    }
    public LiveData<Integer> getScore(){
        return savedStateHandle.getLiveData(KEY_SCORE, 0);
    }
    public void incrementScore(){
//        int currentScore = savedStateHandle.contains(KEY_SCORE) ? savedStateHandle.get(KEY_SCORE) : 0;
        int currentScore;

        if (savedStateHandle.contains(KEY_SCORE)){
            currentScore = savedStateHandle.get(KEY_SCORE);
        }
        else {
            currentScore = 0;
        }

        savedStateHandle.set(KEY_SCORE, currentScore + 1);
    }
}
