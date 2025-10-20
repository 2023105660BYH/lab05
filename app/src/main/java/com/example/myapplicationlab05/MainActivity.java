package com.example.myapplicationlab05;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.view.View;

public class MainActivity extends AppCompatActivity{
@Override
protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(new MyGraphicView(this));

}

private static class MyGraphicView extends View {
    public MyGraphicView(Context context) {
        super(context);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap picture =
                BitmapFactory.decodeResource(getResources(), R.drawable.cat);

        // this.getWidth( )는 현재 뷰(MyGraphicView)의 너비를 구함
        int picX = (this.getWidth() - picture.getWidth()) / 2;
        int picY = (this.getHeight() - picture.getHeight()) / 2;

        canvas.drawBitmap(picture, picX, picY, null);
        picture.recycle();
    }
}
}


