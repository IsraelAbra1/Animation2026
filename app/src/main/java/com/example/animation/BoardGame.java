package com.example.animation;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.NonNull;

public class BoardGame extends View {
    private float cx = 100;
    private float cy = 100;
    private float radius = 50;
    private float dx = 10;
    private float dy = 10;
    private Paint p;


    public BoardGame(Context context) {
        super(context);
        MyThread myThread = new MyThread();
        myThread.start();
        p = new Paint();
        p.setColor(Color.RED);
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        canvas.drawCircle(cx,cy,radius,p);
        move();
        //invalidate();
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

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        super.onTouchEvent(event);

        if(event.getAction() == MotionEvent.ACTION_DOWN)
        {
            cx = event.getX();
            cy = event.getY();
            p.setColor(Color.BLUE);
        }

        if(event.getAction() == MotionEvent.ACTION_MOVE)
        {
            cx = event.getX();
            cy = event.getY();
        }

        if(event.getAction() == MotionEvent.ACTION_UP)
        {
            p.setColor(Color.RED);
        }
        return true;
    }

    class MyThread extends Thread
    {
        @Override
        public void run() {
            super.run();

            while (true)
            {
                try {
                    sleep(40);
                    postInvalidate();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

}
