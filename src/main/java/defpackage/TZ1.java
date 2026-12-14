package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class TZ1 implements WZ1 {
    public final AccessibilityNodeInfo a;
    public final String b;
    public final C9632zr c;

    public TZ1(AccessibilityNodeInfo accessibilityNodeInfo, String str, C9632zr c9632zr) {
        this.a = accessibilityNodeInfo;
        this.b = str;
        this.c = c9632zr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TZ1)) {
            return false;
        }
        TZ1 tz1 = (TZ1) obj;
        return AbstractC2894ag3.b(this.a, tz1.a) && AbstractC2894ag3.b(this.b, tz1.b) && AbstractC2894ag3.b(this.c, tz1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        return "Hit(node=" + this.a + ", label=" + this.b + ", box=" + this.c + ")";
    }
}
