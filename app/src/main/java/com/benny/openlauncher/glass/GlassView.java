package com.benny.openlauncher.glass;
import android.content.Context;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
/** Container that applies the liquid-glass surface and, on API 31+, backdrop blur via RenderEffect on a backdrop view. */
public class GlassView extends FrameLayout {
    public GlassView(Context c){super(c);init();}
    public GlassView(Context c,AttributeSet a){super(c,a);init();}
    private void init(){if(GlassSettings.enabled(getContext()))setBackground(new GlassDrawable(getContext()));}
    public void refresh(){setBackground(GlassSettings.enabled(getContext())?new GlassDrawable(getContext()):null);invalidate();}
    /** Blur whatever is drawn in {@code backdrop} (API 31+); no-op below. */
    public static void applyBackdropBlur(Context c,View backdrop){
        if(Build.VERSION.SDK_INT>=31&&backdrop!=null){
            int blur=GlassSettings.enabled(c)?GlassSettings.blur(c):0;
            backdrop.setRenderEffect(blur>0?RenderEffect.createBlurEffect(blur,blur,Shader.TileMode.CLAMP):null);
        }
    }
    public static void applyGlass(View v){if(v!=null&&GlassSettings.enabled(v.getContext()))v.setBackground(new GlassDrawable(v.getContext()));}
}
