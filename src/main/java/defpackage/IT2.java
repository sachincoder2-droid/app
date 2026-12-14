package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class IT2 extends LT2 {
    public final List a;
    public final boolean b;

    public IT2(List list, boolean z) {
        this.a = list;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IT2)) {
            return false;
        }
        IT2 it2 = (IT2) obj;
        return AbstractC2894ag3.b(this.a, it2.a) && this.b == it2.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Deleted(targets=" + this.a + ", everyone=" + this.b + ")";
    }
}
