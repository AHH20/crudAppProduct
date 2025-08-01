package com.example.bottomnavactivity;

import android.content.Context;
import android.widget.TextView;

import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.utils.MPPointF;

public class MonthMarkerView extends MarkerView {

    private final TextView tvMarker;
    private final String[] meses;

    public MonthMarkerView(Context context, int layoutResource, String[] meses) {
        super(context, layoutResource);
        this.meses = meses;
        tvMarker = findViewById(R.id.tvMarker);
    }

    @Override
    public void refreshContent(Entry e, Highlight highlight) {
        int index = (int) e.getX();
        if (index >= 0 && index < meses.length) {
            tvMarker.setText(meses[index]); // ✅ Solo el mes
        }
        super.refreshContent(e, highlight);
    }

    @Override
    public MPPointF getOffset() {
        return new MPPointF(-(getWidth() / 2f), -getHeight() - 10);
    }

}
