package defpackage;

import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityManager$AccessibilityServicesStateChangeListener;

/* JADX INFO: renamed from: yO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0 implements AccessibilityManager$AccessibilityServicesStateChangeListener {
    public final C9126xy1 a = T03.h(Boolean.FALSE, H53.Y);
    public final /* synthetic */ AO0 b;

    public AccessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0(AO0 ao0) {
        this.b = ao0;
    }

    public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager) {
        this.b.getClass();
        this.a.setValue(Boolean.valueOf(AO0.c(accessibilityManager)));
    }
}
