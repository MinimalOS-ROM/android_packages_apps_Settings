package com.android.settings.system;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;

import androidx.preference.CheckBoxPreference;
import androidx.preference.PreferenceScreen;

import com.android.settings.SettingsPreferenceFragment;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PlayIntegrityDenylistFragment extends SettingsPreferenceFragment {
    private static final String KEY_PIF_DENYLIST = "pif_denylist";

    @Override
    public int getMetricsCategory() {
        return 0;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        PreferenceScreen screen = getPreferenceManager().createPreferenceScreen(getContext());
        setPreferenceScreen(screen);

        PackageManager pm = getPackageManager();
        String saved = Settings.Secure.getString(getContentResolver(), KEY_PIF_DENYLIST);
        Set<String> denied = new HashSet<>();
        if (!TextUtils.isEmpty(saved)) {
            denied.addAll(Arrays.asList(saved.split(",")));
        }

        List<ApplicationInfo> apps = pm.getInstalledApplications(0);
        Collections.sort(apps, new ApplicationInfo.DisplayNameComparator(pm));
        for (ApplicationInfo app : apps) {
            CheckBoxPreference pref = new CheckBoxPreference(getPrefContext());
            pref.setTitle(app.loadLabel(pm));
            pref.setSummary(app.packageName);
            pref.setKey(app.packageName);
            pref.setChecked(denied.contains(app.packageName));
            pref.setOnPreferenceChangeListener((p, newValue) -> {
                if ((Boolean) newValue) {
                    denied.add(app.packageName);
                } else {
                    denied.remove(app.packageName);
                }
                Settings.Secure.putString(getContentResolver(), KEY_PIF_DENYLIST,
                        TextUtils.join(",", denied));
                return true;
            });
            screen.addPreference(pref);
        }
    }
}
