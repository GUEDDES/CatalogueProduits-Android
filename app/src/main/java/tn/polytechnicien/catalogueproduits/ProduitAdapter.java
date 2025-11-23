package tn.polytechnicien.catalogueproduits;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;

public class ProduitAdapter extends BaseAdapter {
    
    private Context context;
    private List<Produit> produits;

    public ProduitAdapter(Context context, List<Produit> produits) {
        this.context = context;
        this.produits = produits;
    }

    @Override
    public int getCount() { return produits.size(); }

    @Override
    public Object getItem(int position) { return produits.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(R.layout.item_produit, parent, false);

            holder = new ViewHolder();
            holder.imageView = convertView.findViewById(R.id.imageViewProduit);
            holder.textViewNom = convertView.findViewById(R.id.textViewNom);
            holder.textViewDesc = convertView.findViewById(R.id.textViewDescription);
            holder.textViewPrix = convertView.findViewById(R.id.textViewPrix);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Produit produit = produits.get(position);
        holder.imageView.setImageResource(produit.getImageResId());
        holder.textViewNom.setText(produit.getNom());
        holder.textViewDesc.setText(produit.getDescription());
        holder.textViewPrix.setText(String.format("%.2f TND", produit.getPrix()));

        return convertView;
    }

    static class ViewHolder {
        ImageView imageView;
        TextView textViewNom;
        TextView textViewDesc;
        TextView textViewPrix;
    }
}
