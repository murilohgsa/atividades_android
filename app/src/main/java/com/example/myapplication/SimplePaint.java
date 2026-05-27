package com.example.myapplication;



import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.skydoves.colorpickerview.ColorEnvelope;
import com.skydoves.colorpickerview.ColorPickerDialog;
import com.skydoves.colorpickerview.listeners.ColorEnvelopeListener;

import java.util.ArrayList;
import java.util.List;

public class SimplePaint extends View {


    List<Paint> mPaintList;
    List<Path> mPathList;
    Paint currentPaint;
    Path currentPath;
    int currentStroke = 20;
    float x0,y0;

    String modoTraco = "tracoLivre";
    public static final String TRACOLIVRE = "tracoLivre";
    public static final String TRACOCIRCULO = "tracoCirculo";
    public static final String TRACOQUADRADO = "tracoQuadrado";


    public void mudaTracoCirculo(){
        modoTraco = TRACOCIRCULO;
    }
    public void mudaTracoQuadrado(){
        modoTraco = TRACOQUADRADO;
    }
    public void mudaTracoLivre(){
        modoTraco = TRACOLIVRE;
    }

    public SimplePaint(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        mPaintList = new ArrayList<>();
        mPathList = new ArrayList<>();

    }

    public void setStrokeWidth(int width){
        currentStroke = width;

    }
    int currentColor = Color.BLACK;


    public void mudarCor(int color){
        currentColor = color;
    }
    private Paint createPaint(){
        //configurando paint
        Paint p = new Paint();
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(currentStroke);
        p.setColor(currentColor);
        p.setAntiAlias(true);

        return p;
    }


    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        for (int i = 0; i< mPathList.size(); i++){
            canvas.drawPath(mPathList.get(i),mPaintList.get(i));
        }
    }


    @Override
    public boolean onTouchEvent(MotionEvent event) {
        float ly, lx;
        lx = event.getX();
        ly = event.getY();


        switch (event.getAction()){
            case (MotionEvent.ACTION_DOWN):
                currentPath = new Path();
                currentPaint = createPaint();
                x0 = lx;
                y0 = ly;
                currentPath.moveTo(lx,ly);

                mPathList.add(currentPath);
                mPaintList.add(currentPaint);
                break;
            case (MotionEvent.ACTION_MOVE):
                if (modoTraco.equals(TRACOLIVRE)){
                    currentPath.lineTo(lx,ly);
                }
                if (modoTraco.equals(TRACOCIRCULO)){

                    Double f = (double) ((lx-x0)*(ly-y0));
                    Double raio = Math.sqrt(f);
                    currentPath.reset();
                    currentPath.addCircle(lx, ly, raio.floatValue(), Path.Direction.CCW);
                }
                if (modoTraco.equals(TRACOQUADRADO)){
                    float f = Math.max(Math.abs(lx-x0), Math.abs(ly-y0));
                    currentPath.reset();

                    currentPath.addRect(x0,y0,x0 + f,y0 + f,Path.Direction.CCW);
                }
                break;
            case (MotionEvent.ACTION_UP):
                if(modoTraco.equals(TRACOLIVRE)){
                    currentPath.lineTo(lx,ly);
                }


                break;
            default:
                break;
        }
        invalidate();
        return true;
    }
}
