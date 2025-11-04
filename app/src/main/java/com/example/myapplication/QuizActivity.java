package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Screen that collects answers about the user's hero preferences.
 */
public class QuizActivity extends AppCompatActivity {

    private RadioGroup approachRadioGroup;
    private Spinner colorSpinner;
    private CheckBox teamPlayerCheckBox;
    private Switch nightMissionSwitch;
    private SeekBar braverySeekBar;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        approachRadioGroup = findViewById(R.id.approachRadioGroup);
        colorSpinner = findViewById(R.id.colorSpinner);
        teamPlayerCheckBox = findViewById(R.id.teamPlayerCheckBox);
        nightMissionSwitch = findViewById(R.id.nightMissionSwitch);
        braverySeekBar = findViewById(R.id.braverySeekBar);

        ArrayAdapter<CharSequence> colorAdapter = ArrayAdapter.createFromResource(
                this,
                R.array.hero_colors,
                android.R.layout.simple_spinner_item
        );
        colorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        colorSpinner.setAdapter(colorAdapter);

        Button seeResultButton = findViewById(R.id.seeResultButton);
        seeResultButton.setOnClickListener(view -> {
            HeroProfile profile = buildHeroProfile();
            if (profile == null) {
                return;
            }
            Intent intent = new Intent(QuizActivity.this, ResultActivity.class);
            intent.putExtra(ResultActivity.EXTRA_HERO_NAME, profile.name);
            intent.putExtra(ResultActivity.EXTRA_HERO_DESCRIPTION, profile.description);
            startActivity(intent);
        });
    }

    @Nullable
    private HeroProfile buildHeroProfile() {
        int selectedApproachId = approachRadioGroup.getCheckedRadioButtonId();
        if (selectedApproachId == -1) {
            Toast.makeText(this, R.string.error_select_option, Toast.LENGTH_SHORT).show();
            return null;
        }

        String selectedColor = colorSpinner.getSelectedItem().toString();
        boolean isTeamPlayer = teamPlayerCheckBox.isChecked();
        boolean enjoysNightMissions = nightMissionSwitch.isChecked();
        int bravery = braverySeekBar.getProgress();

        String heroName;
        String heroDescription;

        if (selectedApproachId == R.id.radioTech) {
            if (enjoysNightMissions && "Preto".equals(selectedColor)) {
                heroName = "Pantera Negra";
                heroDescription = "Estrategico e tecnologico, sempre pronto para proteger Wakanda.";
            } else {
                heroName = "Homem de Ferro";
                heroDescription = "Genio visionario que confia na tecnologia e na criatividade para salvar o dia.";
            }
        } else if (selectedApproachId == R.id.radioStrength) {
            if (isTeamPlayer) {
                heroName = "Capitao America";
                heroDescription = "Lider nato e defensor do trabalho em equipe para superar qualquer obstaculo.";
            } else if (bravery >= 8) {
                heroName = "Thor";
                heroDescription = "Corajoso e poderoso, pronto para enfrentar ameacas cosmicas com o martelo magico.";
            } else {
                heroName = "Hulk";
                heroDescription = "Forca bruta e determinacao para proteger quem voce ama.";
            }
        } else if (selectedApproachId == R.id.radioAgility) {
            if ("Preto".equals(selectedColor) || enjoysNightMissions) {
                heroName = "Pantera Negra";
                heroDescription = "Velocidade, precisao e um senso de responsabilidade que inspira uma nacao.";
            } else if ("Azul".equals(selectedColor)) {
                heroName = "Ms Marvel";
                heroDescription = "Agil e confiante, voando entre as estrelas para garantir a paz.";
            } else {
                heroName = "Homem-Aranha";
                heroDescription = "Agil, inteligente e sempre pronto para fazer a coisa certa, mesmo nos momentos dificeis.";
            }
        } else {
            heroName = "Doutor Estranho";
            heroDescription = "Mestre das artes misticas, defendendo o multiverso com sabedoria e coragem.";
        }

        return new HeroProfile(heroName, heroDescription);
    }

    private static class HeroProfile {
        final String name;
        final String description;

        HeroProfile(String name, String description) {
            this.name = name;
            this.description = description;
        }
    }
}
