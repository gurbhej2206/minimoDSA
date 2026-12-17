package edu.upc.dsa.shooterandroid;
import edu.upc.dsa.shooterandroid.api.Insignia;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.List;

public class InsigniaAdapter extends RecyclerView.Adapter<InsigniaAdapter.ViewHolder> {

    private List<Insignia> insignias;

    public InsigniaAdapter(List<Insignia> insignias) {
        this.insignias = insignias;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ImageView imgInsignia;
        public TextView txtNombre;

        public ViewHolder(View v) {
            super(v);
            imgInsignia = v.findViewById(R.id.imgInsignia);
            txtNombre = v.findViewById(R.id.txtNombreInsignia);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_insignia, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Insignia insignia = insignias.get(position);
        holder.txtNombre.setText(insignia.getNombre());

        if (insignia.getUrl() != null && !insignia.getUrl().isEmpty()) {
            Picasso.get().load(insignia.getUrl()).into(holder.imgInsignia);
        }
    }

    @Override
    public int getItemCount() {
        return insignias == null ? 0 : insignias.size();
    }
}