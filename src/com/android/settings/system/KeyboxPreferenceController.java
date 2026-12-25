package com.android.settings.system;

import android.content.Context;
import android.os.SystemProperties;

import com.android.settings.core.TogglePreferenceController;

public class KeyboxPreferenceController extends TogglePreferenceController {
    private static final String PROP_KEYBOX = "persist.sys.pif.keybox";

    public KeyboxPreferenceController(Context context, String preferenceKey) {
        super(context, preferenceKey);
    }

    @Override
    public int getAvailabilityStatus() {
        return AVAILABLE;
    }

    @Override
    public boolean isChecked() {
        return SystemProperties.getBoolean(PROP_KEYBOX, false);
    }

    @Override
    public boolean setChecked(boolean isChecked) {
        SystemProperties.set(PROP_KEYBOX, isChecked ? "true" : "false");
        return true;
    }

    @Override
    public int getSliceHighlightMenuRes() {
        return 0;
    }
}
