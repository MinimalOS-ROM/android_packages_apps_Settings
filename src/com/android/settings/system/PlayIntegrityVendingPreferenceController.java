package com.android.settings.system;

import android.content.Context;
import android.os.SystemProperties;

import com.android.settings.core.TogglePreferenceController;

public class PlayIntegrityVendingPreferenceController extends TogglePreferenceController {
    private static final String PROP_PIF_VENDING = "persist.sys.pif.vending";

    public PlayIntegrityVendingPreferenceController(Context context, String preferenceKey) {
        super(context, preferenceKey);
    }

    @Override
    public int getAvailabilityStatus() {
        return AVAILABLE;
    }

    @Override
    public boolean isChecked() {
        return SystemProperties.getBoolean(PROP_PIF_VENDING, false);
    }

    @Override
    public boolean setChecked(boolean isChecked) {
        SystemProperties.set(PROP_PIF_VENDING, isChecked ? "true" : "false");
        return true;
    }

    @Override
    public int getSliceHighlightMenuRes() {
        return 0;
    }
}
