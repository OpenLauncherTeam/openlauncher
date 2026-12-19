package com.benny.openlauncher.glass;
import android.content.Context;
import android.graphics.*;
import android.graphics.drawable.Drawable;
/**
 * iOS-style liquid glass surface: translucent fill, specular top highlight,
 * bright rim border and soft inner shadow. True backdrop blur needs a
 * RenderEffect on the content behind (API 31+); this drawable provides the
 * frosted-glass look on every API level and pairs with GlassView's blur.
 */
public final class GlassDrawable extends Drawable {
    private final Paint fill=new Paint(Paint.ANTI_ALIAS_FLAG),rim=new Paint(Paint.ANTI_ALIAS_FLAG),sheen=new Paint(Paint.ANTI_ALIAS_FLAG);
    private final float radius; private final int opacity; private final boolean border;
    public GlassDrawable(Context c){radius=GlassSettings.radiusDp(c)*c.getResources().getDisplayMetrics().density;opacity=GlassSettings.opacity(c);border=GlassSettings.border(c);}
    public GlassDrawable(float radiusPx,int opacityPct,boolean border){radius=radiusPx;opacity=opacityPct;this.border=border;}
    @Override public void draw(Canvas canvas){
        Rect b=getBounds(); if(b.isEmpty())return;
        RectF r=new RectF(b);
        int alpha=Math.round(255f*opacity/100f);
        fill.setShader(new LinearGradient(0,b.top,0,b.bottom,Color.argb(alpha,255,255,255),Color.argb(Math.max(0,alpha-40),210,225,245),Shader.TileMode.CLAMP));
        canvas.drawRoundRect(r,radius,radius,fill);
        sheen.setShader(new LinearGradient(0,b.top,0,b.top+b.height()*0.55f,Color.argb(90,255,255,255),Color.TRANSPARENT,Shader.TileMode.CLAMP));
        canvas.save(); canvas.clipRect(b.left,b.top,b.right,b.top+b.height()*0.55f);
        canvas.drawRoundRect(r,radius,radius,sheen); canvas.restore();
        if(border){rim.setStyle(Paint.Style.STROKE);rim.setStrokeWidth(Math.max(1f,b.width()/360f));
            rim.setShader(new LinearGradient(0,b.top,0,b.bottom,Color.argb(200,255,255,255),Color.argb(60,255,255,255),Shader.TileMode.CLAMP));
            RectF inset=new RectF(r); float h=rim.getStrokeWidth()/2f; inset.inset(h,h);
            canvas.drawRoundRect(inset,radius,radius,rim);}
    }
    @Override public void setAlpha(int a){fill.setAlpha(a);rim.setAlpha(a);sheen.setAlpha(a);}
    @Override public void setColorFilter(ColorFilter cf){fill.setColorFilter(cf);rim.setColorFilter(cf);}
    @Override public int getOpacity(){return PixelFormat.TRANSLUCENT;}
}
