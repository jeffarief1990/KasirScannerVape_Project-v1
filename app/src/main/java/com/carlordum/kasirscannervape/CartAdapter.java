package com.carlordum.kasirscannervape;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onDeleteClick(int position);
        void onEditClick(int position);
    }

    private List<CartItem> itemList;
    private OnItemClickListener listener;

    public CartAdapter(List<CartItem> itemList, OnItemClickListener listener) {
        this.itemList = itemList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cart, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CartItem item = itemList.get(position);
        holder.tvCode.setText("Kode: " + item.getCode());
        holder.tvPrice.setText("Rp " + String.format("%,d", item.getPrice()));
        holder.tvDistri.setText("Distri: " + item.getDistri());

        holder.btnDelete.setOnClickListener(v -> listener.onDeleteClick(position));
        holder.btnEdit.setOnClickListener(v -> listener.onEditClick(position));
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCode, tvPrice, tvDistri;
        ImageButton btnDelete, btnEdit;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCode = itemView.findViewById(R.id.tvItemCode);
            tvPrice = itemView.findViewById(R.id.tvItemPrice);
            tvDistri = itemView.findViewById(R.id.tvItemDistri);
            btnDelete = itemView.findViewById(R.id.btnDeleteItem);
            btnEdit = itemView.findViewById(R.id.btnEditItem);
        }
    }
}
