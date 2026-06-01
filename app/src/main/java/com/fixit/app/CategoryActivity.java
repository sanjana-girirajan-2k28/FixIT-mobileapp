package com.fixit.app;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.fixit.app.adapters.IssueAdapter;
import com.fixit.app.data.DataSource;
import com.fixit.app.databinding.ActivityCategoryBinding;
import com.fixit.app.models.Category;

public class CategoryActivity extends AppCompatActivity {
    public static final String EXTRA_CATEGORY_ID = "categoryId";
    private ActivityCategoryBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityCategoryBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        String catId = getIntent().getStringExtra(EXTRA_CATEGORY_ID);
        Category c = DataSource.findCategory(catId);
        if (c == null) { finish(); return; }

        b.toolbar.setNavigationOnClickListener(v -> finish());
        b.title.setText(c.title);
        b.subtitle.setText(c.description);
        b.icon.setImageResource(c.iconRes);
        b.icon.setColorFilter(c.color);
        b.iconBg.getBackground().setTint((c.color & 0x00FFFFFF) | 0x33000000);

        b.recycler.setLayoutManager(new LinearLayoutManager(this));
        b.recycler.setAdapter(new IssueAdapter(c.id, c.issues));
    }
}
