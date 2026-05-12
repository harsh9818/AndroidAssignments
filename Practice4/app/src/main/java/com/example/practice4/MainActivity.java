package com.example.practice4;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvResult = findViewById(R.id.tvResult);
        Button btnDialog = findViewById(R.id.btnDialog);
        Button btnPopup  = findViewById(R.id.btnPopup);
        TextView tvLongPress = findViewById(R.id.tvLongPress);

        btnDialog.setOnClickListener(v -> showAlertDialog());
        btnPopup.setOnClickListener(v -> showPopupMenu(v));

        // register for context menu on long press
        registerForContextMenu(tvLongPress);
    }

    // 1 — ALERT DIALOG
    private void showAlertDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Alert Dialog")
                .setMessage("This is an Alert Dialog Message")
                .setPositiveButton("Yes", (d, w) ->
                        tvResult.setText("You clicked Yes"))
                .setNegativeButton("No", (d, w) ->
                        tvResult.setText("You clicked No"))
                .show();
    }

    // 2 — POPUP MENU
    private void showPopupMenu(View view) {
        PopupMenu popup = new PopupMenu(this, view);
        popup.getMenu().add("Option 1");
        popup.getMenu().add("Option 2");
        popup.getMenu().add("Option 3");
        popup.setOnMenuItemClickListener(item -> {
            tvResult.setText("Popup: " + item.getTitle());
            return true;
        });
        popup.show();
    }

    // 3 — OPTION MENU (appears in top right 3 dots)
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.option_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menuSettings) {
            tvResult.setText("Settings clicked");
        } else if (item.getItemId() == R.id.menuHelp) {
            tvResult.setText("Help clicked");
        } else if (item.getItemId() == R.id.menuAbout) {
            tvResult.setText("About clicked");
        }
        return true;
    }

    // 4 — CONTEXT MENU (appears on long press)
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Choose Action");
        menu.add(0, 1, 0, "Edit");
        menu.add(0, 2, 0, "Delete");
        menu.add(0, 3, 0, "Share");
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        Toast.makeText(this, "Selected: " + item.getTitle(),
                Toast.LENGTH_SHORT).show();
        return true;
    }
}