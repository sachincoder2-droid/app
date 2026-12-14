package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.media.AudioManager;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureTarget;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class CS1 {
    public static /* bridge */ /* synthetic */ AudioManager.OnCommunicationDeviceChangedListener g(Object obj) {
        return (AudioManager.OnCommunicationDeviceChangedListener) obj;
    }

    public static /* synthetic */ ScrollCaptureTarget i(View view, Rect rect, Point point, ScrollCaptureCallback scrollCaptureCallback) {
        return new ScrollCaptureTarget(view, rect, point, scrollCaptureCallback);
    }

    public static /* bridge */ /* synthetic */ boolean q(Object obj) {
        return obj instanceof AudioManager.OnCommunicationDeviceChangedListener;
    }
}
