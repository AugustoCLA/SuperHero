package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Displays the hero result and allows the user to share or restart the quiz.
 */
public class ResultActivity extends AppCompatActivity {

    public static final String EXTRA_HERO_NAME = "com.example.myapplication.EXTRA_HERO_NAME";
    public static final String EXTRA_HERO_DESCRIPTION = "com.example.myapplication.EXTRA_HERO_DESCRIPTION";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        String heroName = getIntent().getStringExtra(EXTRA_HERO_NAME);
        String heroDescription = getIntent().getStringExtra(EXTRA_HERO_DESCRIPTION);

        if (heroName == null || heroName.isEmpty()) {
            heroName = getString(R.string.unknown_hero);
        }
        if (heroDescription == null || heroDescription.isEmpty()) {
            heroDescription = getString(R.string.unknown_description);
        }

        TextView titleTextView = findViewById(R.id.resultTitleTextView);
        TextView messageTextView = findViewById(R.id.resultMessageTextView);
        ImageView heroImageView = findViewById(R.id.resultHeroImageView);
        Button shareResultButton = findViewById(R.id.shareResultButton);
        Button restartQuizButton = findViewById(R.id.restartQuizButton);

        titleTextView.setText(heroName);
        String resultText = getString(R.string.hero_result_format, heroName, heroDescription);
        messageTextView.setText(resultText);
        heroImageView.setImageResource(resolveHeroDrawable(heroName));

        shareResultButton.setOnClickListener(v -> shareResult(resultText));
        restartQuizButton.setOnClickListener(v -> {
            Intent restartIntent = new Intent(ResultActivity.this, MainActivity.class);
            restartIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(restartIntent);
            finish();
        });
    }

    private void shareResult(String message) {
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.result_share_title));
        shareIntent.putExtra(Intent.EXTRA_TEXT, message);
        startActivity(Intent.createChooser(shareIntent, getString(R.string.share_chooser_title)));
    }

    @DrawableRes
    private int resolveHeroDrawable(String heroName) {
        if (heroName.contains("Ferro")) {
            return R.drawable.hero_ironman;
        } else if (heroName.contains("Capit")) {
            return R.drawable.hero_captain;
        } else if (heroName.contains("Thor")) {
            return R.drawable.hero_thor;
        } else if (heroName.contains("Hulk")) {
            return R.drawable.hero_hulk;
        } else if (heroName.contains("Pantera")) {
            return R.drawable.hero_panther;
        } else if (heroName.contains("Aranha")) {
            return R.drawable.hero_spiderman;
        } else if (heroName.contains("Marvel")) {
            return R.drawable.hero_marvel;
        } else if (heroName.contains("Estranho")) {
            return R.drawable.hero_strange;
        } else {
            return R.mipmap.ic_launcher_round;
        }
    }
}
