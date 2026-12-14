package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: uY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8208uY0 {
    public final AccessibilityNodeInfo a;
    public final C2493Xz b;

    public C8208uY0(AccessibilityNodeInfo accessibilityNodeInfo, C2493Xz c2493Xz) {
        this.a = accessibilityNodeInfo;
        this.b = c2493Xz;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8208uY0)) {
            return false;
        }
        C8208uY0 c8208uY0 = (C8208uY0) obj;
        return AbstractC2894ag3.b(this.a, c8208uY0.a) && AbstractC2894ag3.b(this.b, c8208uY0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NodeCandidate(node=" + this.a + ", candidate=" + this.b + ")";
    }
}
