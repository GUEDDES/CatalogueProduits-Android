package tn.polytechnicien.catalogueproduits;

public class Produit {
    private String nom;
    private String description;
    private double prix;
    private int imageResId;

    public Produit(String nom, String description, double prix, int imageResId) {
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.imageResId = imageResId;
    }

    // Getters
    public String getNom() { return nom; }
    public String getDescription() { return description; }
    public double getPrix() { return prix; }
    public int getImageResId() { return imageResId; }

    // Setters
    public void setNom(String nom) { this.nom = nom; }
    public void setDescription(String description) { this.description = description; }
    public void setPrix(double prix) { this.prix = prix; }
    public void setImageResId(int imageResId) { this.imageResId = imageResId; }
}
