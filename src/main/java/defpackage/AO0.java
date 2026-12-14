package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AO0 implements AccessibilityManager.AccessibilityStateChangeListener, InterfaceC2232Vl2 {
    public final C9126xy1 O = T03.h(Boolean.FALSE, H53.Y);
    public final AccessibilityManagerTouchExplorationStateChangeListenerC9508zO0 P;
    public final AccessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0 Q;

    public AO0(boolean z, boolean z2) {
        AccessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0 accessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0 = null;
        this.P = z ? new AccessibilityManagerTouchExplorationStateChangeListenerC9508zO0() : null;
        if (z2 && Build.VERSION.SDK_INT >= 33) {
            accessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0 = new AccessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0(this);
        }
        this.Q = accessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0;
    }

    public static boolean c(AccessibilityManager accessibilityManager) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16);
        int size = enabledAccessibilityServiceList.size();
        for (int i = 0; i < size; i++) {
            String settingsActivityName = enabledAccessibilityServiceList.get(i).getSettingsActivityName();
            if (settingsActivityName != null && AbstractC5868ln2.x(settingsActivityName, "SwitchAccess", false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    @Override // defpackage.InterfaceC2232Vl2
    public final Object getValue() {
        boolean z = false;
        if (((Boolean) this.O.getValue()).booleanValue()) {
            AccessibilityManagerTouchExplorationStateChangeListenerC9508zO0 accessibilityManagerTouchExplorationStateChangeListenerC9508zO0 = this.P;
            if (accessibilityManagerTouchExplorationStateChangeListenerC9508zO0 != null ? ((Boolean) accessibilityManagerTouchExplorationStateChangeListenerC9508zO0.a.getValue()).booleanValue() : false) {
                z = true;
            } else {
                AccessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0 accessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0 = this.Q;
                if (accessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0 != null ? ((Boolean) accessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0.a.getValue()).booleanValue() : false) {
                    z = true;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.O.setValue(Boolean.valueOf(z));
    }
}
