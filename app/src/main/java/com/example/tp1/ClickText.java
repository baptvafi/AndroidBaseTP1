package com.example.tp1;

import static android.graphics.BitmapFactory.decodeResource;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;


public class ClickText extends View {
    float xText, yText, x1, x2, y1, y2;
    int compteur;
    public ClickText(Context context, AttributeSet attrs) {
        super(context, attrs);
        setXYText (600,600);
        compteur = 0;
        timerHandler.postDelayed(updateTimerThread, 10);
    }
    public void setXYText (float x, float y){
        xText = x;
        yText = y;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Paint p = new Paint();
        p.setTextSize(100);
        String texte = "n" + compteur;
        canvas.drawText(texte, xText, yText, p);

        //super.onDraw(canvas);
    }
    @Override
    public boolean onTouchEvent(MotionEvent event){
        float dx, dy;
        String direction;
        switch(event.getAction()) {
            case(MotionEvent.ACTION_DOWN):
                x1 = event.getX();
                y1 = event.getY();
                Log.i("pacman", "appuyé");
                break;
            case(MotionEvent.ACTION_UP): {
                x2 = event.getX();
                y2 = event.getY();
                dx = x2-x1;
                dy = y2-y1;
// Use dx and dy to determine the direction of the move
                if(Math.abs(dx) > Math.abs(dy)) {
                    if(dx>0)
                        direction = "right";
                    else
                        direction = "left";
                } else {
                    if(dy>0)
                        direction = "down";
                    else
                        direction = "up";
                }
                Log.i("pacman", "laché " + direction);
                Log.i("pacman", "dx = " + dx +"; dy = " + dy);
                break;
            }
        }
        invalidate();
        return true;
    }
    Handler timerHandler = new Handler();
    Runnable updateTimerThread = new Runnable() {
        public void run() {
            timerHandler.postDelayed(this,1000);
            compteur++;
            invalidate(); // appel de onDraw pour redessiner

        }
    };
}
