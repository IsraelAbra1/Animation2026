package com.example.animation;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

import androidx.annotation.NonNull;

public class BoardGame extends View {
    private float cx = 100;
    private float cy = 100;
    private float radius = 50;
    private float dx = 10;
    private float dy = 10;


    public BoardGame(Context context) {
        super(context);
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        Paint p = new Paint();
        p.setColor(Color.RED);
        canvas.drawCircle(cx,cy,radius,p);
        move();
        invalidate();
    }

    private void move()
    {
        cx = cx + dx;
        cy = cy + dy;

        if(cx - radius <= 0 || cx + radius >= getWidth())
        {
            dx = - dx;
        }
        if(cy - radius <= 0 || cy + radius >= getHeight())
        {
            dy = -dy;
        }
    }

}
