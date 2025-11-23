package tn.polytechnicien.catalogueproduits;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class DetailActivity extends AppCompatActivity {

    private ImageView imageView;
    private TextView textViewNom, textViewDescription, textViewPrix;
    private Button buttonRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        imageView = findViewById(R.id.imageViewDetail);
        textViewNom = findViewById(R.id.textViewNomDetail);
        textViewDescription = findViewById(R.id.textViewDescriptionDetail);
        textViewPrix = findViewById(R.id.textViewPrixDetail);
        buttonRetour = findViewById(R.id.buttonRetour);

        Intent intent = getIntent();
        if (intent != null) {
            String nom = intent.getStringExtra("nom");
            String description = intent.getStringExtra("description");
            double prix = intent.getDoubleExtra("prix", 0.0);
            int imageResId = intent.getIntExtra("image", R.drawable.ic_launcher_foreground);

            imageView.setImageResource(imageResId);
            textViewNom.setText(nom);
            textViewDescription.setText(description);
            textViewPrix.setText(String.format("%.2f TND", prix));
        }

        buttonRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
