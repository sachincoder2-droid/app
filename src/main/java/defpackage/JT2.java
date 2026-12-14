package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class JT2 extends LT2 {
    public final List a;
    public final boolean b;

    public JT2(ArrayList arrayList, boolean z) {
        this.a = arrayList;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JT2)) {
            return false;
        }
        JT2 jt2 = (JT2) obj;
        return AbstractC2894ag3.b(this.a, jt2.a) && this.b == jt2.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Preview(targets=" + this.a + ", everyone=" + this.b + ")";
    }
}
