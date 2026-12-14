package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class XZ1 {
    public final int a;
    public final AccessibilityNodeInfo b;
    public final C9632zr c;
    public final String d;
    public final String e;

    public XZ1(int i, AccessibilityNodeInfo accessibilityNodeInfo, C9632zr c9632zr, String str, String str2) {
        this.a = i;
        this.b = accessibilityNodeInfo;
        this.c = c9632zr;
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XZ1)) {
            return false;
        }
        XZ1 xz1 = (XZ1) obj;
        return this.a == xz1.a && AbstractC2894ag3.b(this.b, xz1.b) && AbstractC2894ag3.b(this.c, xz1.c) && AbstractC2894ag3.b(this.d, xz1.d) && AbstractC2894ag3.b(this.e, xz1.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC9355yo2.d((this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31)) * 31, this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Row(handle=");
        sb.append(this.a);
        sb.append(", node=");
        sb.append(this.b);
        sb.append(", box=");
        sb.append(this.c);
        sb.append(", label=");
        sb.append(this.d);
        sb.append(", fingerprint=");
        return NK.h(sb, this.e, ")");
    }
}
