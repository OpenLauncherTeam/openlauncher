package com.benny.openlauncher.fragment;
import android.os.Bundle;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceScreen;
import androidx.preference.SeekBarPreference;
import androidx.preference.SwitchPreferenceCompat;
import com.benny.openlauncher.glass.GlassSettings;
/** Simple liquid-glass settings: enable, blur, opacity, corner radius, rim border. */
public class SettingsGlassFragment extends SettingsBaseFragment {
    @Override public void onCreatePreferences(Bundle savedInstanceState,String rootKey){
        super.onCreatePreferences(savedInstanceState,rootKey);
        PreferenceScreen screen=getPreferenceManager().createPreferenceScreen(getContext());
        screen.setTitle("Liquid Glass");
        PreferenceCategory cat=new PreferenceCategory(getContext());
        cat.setTitle("Liquid Glass");
        screen.addPreference(cat);
        SwitchPreferenceCompat enabled=new SwitchPreferenceCompat(getContext());
        enabled.setKey(GlassSettings.KEY_ENABLED); enabled.setTitle("Enable liquid glass");
        enabled.setSummary("Frosted translucent dock, drawer and search bar");
        enabled.setDefaultValue(true); cat.addPreference(enabled);
        cat.addPreference(seek(GlassSettings.KEY_BLUR,"Blur radius",40,18));
        cat.addPreference(seek(GlassSettings.KEY_OPACITY,"Opacity %",90,28));
        cat.addPreference(seek(GlassSettings.KEY_RADIUS,"Corner radius (dp)",48,28));
        SwitchPreferenceCompat border=new SwitchPreferenceCompat(getContext());
        border.setKey(GlassSettings.KEY_BORDER); border.setTitle("Bright rim border");
        border.setDefaultValue(true); cat.addPreference(border);
        setPreferenceScreen(screen);
    }
    private SeekBarPreference seek(String key,String title,int max,int def){
        SeekBarPreference p=new SeekBarPreference(getContext());
        p.setKey(key); p.setTitle(title); p.setMax(max); p.setDefaultValue(def);
        p.setShowSeekBarValue(true); return p;
    }
    @Override public void updateSummaries(){}
}
