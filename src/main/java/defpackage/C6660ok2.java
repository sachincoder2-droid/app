package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ok2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6660ok2 extends AbstractC7731sk2 {
    public final List a;
    public final List b;

    public C6660ok2(ArrayList arrayList, List list) {
        this.a = list;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6660ok2)) {
            return false;
        }
        C6660ok2 c6660ok2 = (C6660ok2) obj;
        return AbstractC2894ag3.b(this.a, c6660ok2.a) && AbstractC2894ag3.b(this.b, c6660ok2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ambiguous(candidates=" + this.a + ", sans=" + this.b + ")";
    }
}
