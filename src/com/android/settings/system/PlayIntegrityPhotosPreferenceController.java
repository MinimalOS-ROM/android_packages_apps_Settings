package com.android.settings.system;

import android.content.Context;
import android.os.SystemProperties;

import com.android.settings.core.TogglePreferenceController;

public class PlayIntegrityPhotosPreferenceController extends TogglePreferenceController {
    private static final String PROP_PIF_PHOTOS = "persist.sys.pif.photos";

    public PlayIntegrityPhotosPreferenceController(Context context, String preferenceKey) {
        super(context, preferenceKey);
    }

    @Override
    public int getAvailabilityStatus() {
        return AVAILABLE;
    }

    @Override
    public boolean isChecked() {
        return SystemProperties.getBoolean(PROP_PIF_PHOTOS, false);
    }

    @Override
    public boolean setChecked(boolean isChecked) {
        SystemProperties.set(PROP_PIF_PHOTOS, isChecked ? "true" : "false");
        return true;
    }

    @Override
    public int getSliceHighlightMenuRes() {
        return 0;
    }
}
