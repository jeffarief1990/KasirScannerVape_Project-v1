package com.carlordum.kasirscannervape;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvCart;
    private TextView tvTotalItems, tvTotalPrice, tvChangeAmount;
    private TextInputEditText etCashReceived;
    private MaterialButton btnPay, btnAddManual;
    
    private List<CartItem> cartList = new ArrayList<>();
    private CartAdapter adapter;
    private int totalPriceSum = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvCart = findViewById(R.id.rvCart);
        tvTotalItems = findViewById(R.id.tvTotalItems);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        tvChangeAmount = findViewById(R.id.tvChangeAmount);
        etCashReceived = findViewById(R.id.etCashReceived);
        btnPay = findViewById(R.id.btnPay);
        btnAddManual = findViewById(R.id.btnAddManual);

        adapter = new CartAdapter(cartList, new CartAdapter.OnItemClickListener() {
            @Override
            public void onDeleteClick(int position) {
                cartList.remove(position);
                adapter.notifyItemRemoved(position);
                updateTotals();
            }

            @Override
            public void onEditClick(int position) {
                // Edit item logic
            }
        });

        rvCart.setLayoutManager(new LinearLayoutManager(this));
        rvCart.setAdapter(adapter);

        btnPay.setOnClickListener(v -> calculateChange());
        btnAddManual.setOnClickListener(v -> {
            // Manual Add Dialog logic
            addItem("53", 110000, "TV");
        });
    }

    public void addItem(String code, int price, String distri) {
        cartList.add(new CartItem(code, price, distri));
        adapter.notifyItemInserted(cartList.size() - 1);
        updateTotals();
    }

    private void updateTotals() {
        totalPriceSum = 0;
        for (CartItem item : cartList) {
            totalPriceSum += item.getPrice();
        }
        tvTotalItems.setText(cartList.size() + " Item");
        tvTotalPrice.setText("Rp " + String.format("%,d", totalPriceSum));
    }

    private void calculateChange() {
        String cashStr = etCashReceived.getText().toString().trim();
        if (cashStr.isEmpty()) {
            Toast.makeText(this, "Masukkan nominal tunai", Toast.LENGTH_SHORT).show();
            return;
        }
        int cash = Integer.parseInt(cashStr);
        if (cash >= totalPriceSum) {
            int change = cash - totalPriceSum;
            tvChangeAmount.setText("Kembalian: Rp " + String.format("%,d", change));
        } else {
            tvChangeAmount.setText("Uang Kurang!");
        }
    }
}
