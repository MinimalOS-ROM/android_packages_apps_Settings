package com.android.settings.system;

import android.content.Context;
import android.os.SystemProperties;

import com.android.settings.core.TogglePreferenceController;

public class HideDevOptionsPreferenceController extends TogglePreferenceController {
    private static final String PROP_HIDE_DEV = "persist.sys.pif.hide_dev";

    public HideDevOptionsPreferenceController(Context context, String preferenceKey) {
        super(context, preferenceKey);
    }

    @Override
    public int getAvailabilityStatus() {
        return AVAILABLE;
    }

    @Override
    public boolean isChecked() {
        return SystemProperties.getBoolean(PROP_HIDE_DEV, false);
    }

    @Override
    public boolean setChecked(boolean isChecked) {
        SystemProperties.set(PROP_HIDE_DEV, isChecked ? "true" : "false");
        return true;
    }

    @Override
    public int getSliceHighlightMenuRes() {
        return 0;
    }
}
