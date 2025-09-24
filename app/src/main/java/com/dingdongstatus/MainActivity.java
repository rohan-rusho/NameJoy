package com.dingdongstatus;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText inputName;
    private TextView textResultPlaceholder, textSurpriseResult;
    private Button btnSurpriseMe, btnShare, btnCopy;

    private String[] surpriseMessages = {
            "Wow, %s! Did you know your name means 'joy' in the language of awesome?",
            "%s, you light up the world like a thousand stars!",
            "Surprise! %s, you're the secret ingredient to happiness today.",
            "Breaking news: %s is officially the coolest person here! 🎉",
            "Hey %s! If awesomeness had a face, it would look like you.",
            "Fun fact: %s's smile can power a small city.",
            "%s, your name just broke the charm-o-meter!",
            "Superhero Alert: %s, a.k.a. The Joy Bringer!",
            "%s, you make every day brighter. 🌈",
            "If I had a trophy for every time you were amazing, %s, I'd need a bigger shelf!"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputName = findViewById(R.id.inputName);
        textResultPlaceholder = findViewById(R.id.textResultPlaceholder);
        textSurpriseResult = findViewById(R.id.textSurpriseResult);
        btnSurpriseMe = findViewById(R.id.btnSurpriseMe);
        btnShare = findViewById(R.id.btnShare);
        btnCopy = findViewById(R.id.btnCopy);

        btnSurpriseMe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showSurprise();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });
    }

    private void showSurprise() {
        String name = inputName.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
            return;
        }

        Random random = new Random();
        int idx = random.nextInt(surpriseMessages.length);
        String surprise = String.format(surpriseMessages[idx], name);

        textSurpriseResult.setText(surprise);
        textResultPlaceholder.setVisibility(View.GONE);
        textSurpriseResult.setVisibility(View.VISIBLE);

        btnShare.setVisibility(View.VISIBLE);
        btnCopy.setVisibility(View.VISIBLE);
    }

    private void shareResult() {
        String result = textSurpriseResult.getText().toString();
        if (!result.isEmpty()) {
            Intent shareIntent = new Intent();
            shareIntent.setAction(Intent.ACTION_SEND);
            shareIntent.putExtra(Intent.EXTRA_TEXT, result);
            shareIntent.setType("text/plain");
            startActivity(Intent.createChooser(shareIntent, "Share via"));
        }
    }

    private void copyResult() {
        String result = textSurpriseResult.getText().toString();
        if (!result.isEmpty()) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("NameJoy Surprise", result);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Surprise copied to clipboard", Toast.LENGTH_SHORT).show();
        }
    }
}