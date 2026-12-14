package defpackage;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;

/* JADX INFO: loaded from: classes.dex */
public final class AY0 extends AccessibilityService.GestureResultCallback {
    public final /* synthetic */ InterfaceC0139Bi0 a;

    public AY0(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.a = interfaceC0139Bi0;
    }

    @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
    public final void onCancelled(GestureDescription gestureDescription) {
        this.a.k(Boolean.FALSE);
    }

    @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
    public final void onCompleted(GestureDescription gestureDescription) {
        this.a.k(Boolean.TRUE);
    }
}
