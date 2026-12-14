package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class DN1 {
    public final float a;
    public final List b;

    public DN1(float f, List list) {
        this.a = f;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DN1)) {
            return false;
        }
        DN1 dn1 = (DN1) obj;
        return Float.compare(this.a, dn1.a) == 0 && AbstractC2894ag3.b(this.b, dn1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Fit(fontSize=" + this.a + ", lines=" + this.b + ")";
    }
}
