package ec.edu.espoch.fie.finder.ui.lista;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.color.MaterialColors;

import java.util.List;

import ec.edu.espoch.fie.finder.R;
import ec.edu.espoch.fie.finder.data.Espacio;
import ec.edu.espoch.fie.finder.data.TipoEspacio;

/** Adaptador de la lista clasificada por bloque (LP-06). */
final class EspacioAdapter extends ListAdapter<ElementoLista, RecyclerView.ViewHolder> {

    interface OnEspacioClick {
        void onClick(@NonNull Espacio espacio);
    }

    private static final DiffUtil.ItemCallback<ElementoLista> DIFERENCIAS =
            new DiffUtil.ItemCallback<ElementoLista>() {
                @Override
                public boolean areItemsTheSame(@NonNull ElementoLista a, @NonNull ElementoLista b) {
                    return a.clave().equals(b.clave());
                }

                @Override
                public boolean areContentsTheSame(@NonNull ElementoLista a, @NonNull ElementoLista b) {
                    // Los datos del catalogo son de solo lectura: misma clave, mismo contenido.
                    return true;
                }
            };

    private final OnEspacioClick listener;

    EspacioAdapter(@NonNull OnEspacioClick listener) {
        super(DIFERENCIAS);
        this.listener = listener;
    }

    /** Muestra los espacios agrupados; {@code alTerminar} se ejecuta cuando la lista ya cambio. */
    void mostrar(@NonNull List<Espacio> espacios, @NonNull Runnable alTerminar) {
        submitList(ElementoLista.agrupar(espacios), alTerminar);
    }

    @Override
    public int getItemViewType(int position) {
        return getItem(position).tipoVista;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        if (viewType == ElementoLista.TIPO_ENCABEZADO) {
            return new EncabezadoHolder(inflater.inflate(R.layout.item_encabezado_bloque, parent, false));
        }
        return new EspacioHolder(inflater.inflate(R.layout.item_espacio, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        ElementoLista fila = getItem(position);
        if (holder instanceof EncabezadoHolder) {
            ((EncabezadoHolder) holder).tvBloque.setText(fila.bloque);
        } else if (fila.espacio != null) {
            ((EspacioHolder) holder).enlazar(fila.espacio, listener);
        }
    }

    static final class EncabezadoHolder extends RecyclerView.ViewHolder {
        final TextView tvBloque;

        EncabezadoHolder(@NonNull View itemView) {
            super(itemView);
            tvBloque = (TextView) itemView;
        }
    }

    static final class EspacioHolder extends RecyclerView.ViewHolder {
        private final ImageView ivTipo;
        private final TextView tvNombre;
        private final TextView tvSubtitulo;

        EspacioHolder(@NonNull View itemView) {
            super(itemView);
            ivTipo = itemView.findViewById(R.id.ivTipo);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvSubtitulo = itemView.findViewById(R.id.tvSubtitulo);
        }

        void enlazar(@NonNull Espacio espacio, @NonNull OnEspacioClick listener) {
            Context ctx = itemView.getContext();
            TipoEspacio tipo = espacio.getTipo();
            int attrFondo;
            int attrIcono;
            switch (tipo) {
                case LABORATORIO:
                    attrFondo = com.google.android.material.R.attr.colorTertiaryContainer;
                    attrIcono = com.google.android.material.R.attr.colorOnTertiaryContainer;
                    break;
                case OTRO:
                    attrFondo = com.google.android.material.R.attr.colorSecondaryContainer;
                    attrIcono = com.google.android.material.R.attr.colorOnSecondaryContainer;
                    break;
                default:
                    attrFondo = com.google.android.material.R.attr.colorPrimaryContainer;
                    attrIcono = com.google.android.material.R.attr.colorOnPrimaryContainer;
            }
            int fondo = MaterialColors.getColor(itemView, attrFondo);
            int icono = MaterialColors.getColor(itemView, attrIcono);
            ivTipo.setImageResource(tipo.getIcono());
            ivTipo.setBackgroundTintList(ColorStateList.valueOf(fondo));
            ivTipo.setImageTintList(ColorStateList.valueOf(icono));

            tvNombre.setText(espacio.getNombreOficial());
            String categoria = espacio.getCategoria() != null
                    ? espacio.getCategoria() : ctx.getString(tipo.getEtiqueta());
            tvSubtitulo.setText(ctx.getString(R.string.lista_subtitulo_item,
                    categoria, espacio.getPiso()));
            itemView.setOnClickListener(v -> listener.onClick(espacio));
        }
    }
}
