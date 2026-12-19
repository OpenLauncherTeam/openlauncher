package com.benny.openlauncher.glass;
import android.content.Context;
import android.content.SharedPreferences;
/** Liquid-glass appearance settings, stored in the app's "app" prefs file. */
public final class GlassSettings {
    public static final String KEY_ENABLED="glass_enabled",KEY_BLUR="glass_blur",KEY_OPACITY="glass_opacity",KEY_RADIUS="glass_radius",KEY_BORDER="glass_border";
    private GlassSettings(){}
    public static SharedPreferences prefs(Context c){return c.getSharedPreferences("app",Context.MODE_PRIVATE);}
    public static boolean enabled(Context c){return prefs(c).getBoolean(KEY_ENABLED,true);}
    public static int blur(Context c){return clamp(prefs(c).getInt(KEY_BLUR,18),0,40);}
    public static int opacity(Context c){return clamp(prefs(c).getInt(KEY_OPACITY,28),0,90);}
    public static int radiusDp(Context c){return clamp(prefs(c).getInt(KEY_RADIUS,28),0,48);}
    public static boolean border(Context c){return prefs(c).getBoolean(KEY_BORDER,true);}
    private static int clamp(int v,int lo,int hi){return Math.max(lo,Math.min(hi,v));}
}
