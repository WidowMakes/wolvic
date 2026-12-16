/* -*- Mode: Java; c-basic-offset: 4; tab-width: 4; indent-tabs-mode: nil; -*-
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/. */

package com.igalia.wolvic;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.KeyEvent;

import com.google.androidgamesdk.GameActivity;
import com.igalia.wolvic.ui.widgets.WidgetManagerDelegate;
import com.igalia.wolvic.utils.DeviceType;

public class PlatformActivity extends GameActivity {

    private static final String ANDROID_XR_OPENXR_FEATURE = "android.software.xr.api.openxr";
    private static final String HAND_TRACKING_PERMISSION = "android.permission.HAND_TRACKING";
    private static final int HAND_TRACKING_PERMISSION_REQUEST_CODE = 1144;

    public static boolean filterPermission(final String aPermission) {
        // Dummy implementation.
        return false;
    }

    public static boolean isPositionTrackingSupported() {
        // Dummy implementation.
        return true;
    }

    public final PlatformActivityPlugin createPlatformPlugin(WidgetManagerDelegate delegate) { return null; }

    protected Intent getStoreIntent() {
        // Dummy implementation.
        return null;
    }

    protected String getEyeTrackingPermissionString() {
        return isAndroidXRDevice() ? "android.permission.EYE_TRACKING_FINE"
                                   : "com.magicleap.permission.EYE_TRACKING";
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        final boolean isAndroidXR = isAndroidXRDevice();
        DeviceType.setAndroidXR(isAndroidXR);
        super.onCreate(savedInstanceState);
        if (isAndroidXR
                && checkSelfPermission(HAND_TRACKING_PERMISSION) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{HAND_TRACKING_PERMISSION},
                    HAND_TRACKING_PERMISSION_REQUEST_CODE);
        }
    }

    private boolean isAndroidXRDevice() {
        return getPackageManager().hasSystemFeature(ANDROID_XR_OPENXR_FEATURE);
    }

    @Override
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK) {
            // GameActivity does not invoke onBackPressed() on KEYCODE_BACK
            onBackPressed();
        }
        return super.onKeyUp(keyCode, event);
    }

    protected native void queueRunnable(Runnable aRunnable);
    protected native boolean platformExit();
}
