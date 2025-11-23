package tn.polytechnicien.catalogueproduits;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private List<Produit> produits;
    private ProduitAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listViewProduits);

        produits = new ArrayList<>();
        produits.add(new Produit(
            "Ordinateur Portable",
            "PC portable haute performance 15 pouces",
            2500.00,
            R.drawable.ic_launcher_foreground
        ));
        produits.add(new Produit(
            "Smartphone",
            "Smartphone derniere generation 5G",
            1800.00,
            R.drawable.ic_launcher_foreground
        ));
        produits.add(new Produit(
            "Tablette",
            "Tablette 10 pouces pour productivite",
            1200.00,
            R.drawable.ic_launcher_foreground
        ));
        produits.add(new Produit(
            "Ecouteurs Bluetooth",
            "Ecouteurs sans fil avec reduction de bruit",
            350.00,
            R.drawable.ic_launcher_foreground
        ));
        produits.add(new Produit(
            "Souris Gaming",
            "Souris ergonomique pour gamers",
            120.00,
            R.drawable.ic_launcher_foreground
        ));

        adapter = new ProduitAdapter(this, produits);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Produit produitSelectionne = produits.get(position);

                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                intent.putExtra("nom", produitSelectionne.getNom());
                intent.putExtra("description", produitSelectionne.getDescription());
                intent.putExtra("prix", produitSelectionne.getPrix());
                intent.putExtra("image", produitSelectionne.getImageResId());

                startActivity(intent);
            }
        });
    }
}
