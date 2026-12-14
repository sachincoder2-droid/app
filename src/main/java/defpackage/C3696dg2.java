package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: dg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3696dg2 {
    public final C4499gg2 a;
    public final List b;
    public final boolean c;

    public C3696dg2(C4499gg2 c4499gg2, ArrayList arrayList, boolean z) {
        this.a = c4499gg2;
        this.b = arrayList;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3696dg2)) {
            return false;
        }
        C3696dg2 c3696dg2 = (C3696dg2) obj;
        return AbstractC2894ag3.b(this.a, c3696dg2.a) && AbstractC2894ag3.b(this.b, c3696dg2.b) && this.c == c3696dg2.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Replayed(state=");
        sb.append(this.a);
        sb.append(", steps=");
        sb.append(this.b);
        sb.append(", ok=");
        return PU1.e(sb, this.c, ")");
    }
}
