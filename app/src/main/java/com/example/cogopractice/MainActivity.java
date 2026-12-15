package com.example.cogopractice;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
public class MainActivity extends Activity {
    Handler handle = new Handler(Looper.getMainLooper()); // ② 상태 및 UI Handler
    FrameLayout field;
    View ball;
    float x, y, dx = 3f, dy = 7f;
    boolean moving;
    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        setContentView(R.layout.activity_main);
        field = findViewById(R.id.field);
        ball = findViewById(R.id.ball);
    }
    public void startBall(View view) {
        if (!moving) { moving = true; handle.post(step); }
    }
    public void speedUp(View view) {
        dx = Math.copySign(Math.min(Math.abs(dx) + 2, 18), dx);
        dy = Math.copySign(Math.min(Math.abs(dy) + 2, 18), dy);
    }
    final Runnable step = new Runnable() {
        @Override public void run() {
            if (!moving) return;
            float maxX = Math.max(0, field.getWidth() - ball.getWidth());
            float maxY = Math.max(0, field.getHeight() - ball.getHeight());
            x += dx; y += dy;
            if (x < 0 || x > maxX) { dx = -dx; x = Math.max(0, Math.min(maxX, x)); }
            if (y < 0 || y > maxY) { dy = -dy; y = Math.max(0, Math.min(maxY, y)); }
            ball.setX(x); ball.setY(y);
            handle.postDelayed(this, 16); // 메인 스레드에서 일정 간격으로 다음 프레임
        }
    };
    @Override protected void onStop() {
        moving = false;
        handle.removeCallbacks(step);
        super.onStop();
    }
}
