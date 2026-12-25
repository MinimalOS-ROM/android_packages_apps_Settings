package com.android.settings.system;

import com.android.settings.R;
import com.android.settings.dashboard.DashboardFragment;

public class SpoofingFragment extends DashboardFragment {
    private static final String TAG = "SpoofingFragment";

    @Override
    public int getMetricsCategory() {
        return 0;
    }

    @Override
    protected String getLogTag() {
        return TAG;
    }

    @Override
    protected int getPreferenceScreenResId() {
        return R.xml.spoofing_settings;
    }
}
