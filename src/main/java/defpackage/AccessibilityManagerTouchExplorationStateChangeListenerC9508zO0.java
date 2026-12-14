package defpackage;

import android.view.accessibility.AccessibilityManager;

/* JADX INFO: renamed from: zO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityManagerTouchExplorationStateChangeListenerC9508zO0 implements AccessibilityManager.TouchExplorationStateChangeListener {
    public final C9126xy1 a = T03.h(Boolean.FALSE, H53.Y);

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.a.setValue(Boolean.valueOf(z));
    }
}
