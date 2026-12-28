package com.zenvora.nexus;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        FrameLayout root = new FrameLayout(this);

        ImageView background = new ImageView(this);
        background.setImageResource(R.drawable.nexus_background);
        background.setScaleType(ImageView.ScaleType.CENTER_CROP);
        root.addView(background, new FrameLayout.LayoutParams(
            -1, -1
        ));

        ViewOverlay overlay = new ViewOverlay(this);
        root.addView(overlay);

        TextView title = new TextView(this);
        title.setText("NEXUS TERMINAL\n\nTerminal engine initialization");
        title.setTextColor(Color.WHITE);
        title.setTextSize(19);
        title.setGravity(Gravity.CENTER);
        title.setShadowLayer(8, 1, 1, Color.BLACK);

        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
            -1, -1
        );
        params.setMargins(24, 24, 24, 24);
        root.addView(title, params);

        setContentView(root);
    }

    private static class ViewOverlay extends android.view.View {
        public ViewOverlay(Activity activity) {
            super(activity);
            setBackgroundColor(0x55030A18);
        }
    }
}
