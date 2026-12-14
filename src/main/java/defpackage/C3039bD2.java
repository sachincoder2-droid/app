package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: bD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3039bD2 {
    public final boolean a;
    public final List b;
    public final int c;

    public C3039bD2(int i, ArrayList arrayList, boolean z) {
        this.a = z;
        this.b = arrayList;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3039bD2)) {
            return false;
        }
        C3039bD2 c3039bD2 = (C3039bD2) obj;
        return this.a == c3039bD2.a && AbstractC2894ag3.b(this.b, c3039bD2.b) && this.c == c3039bD2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC9355yo2.e(this.b, Boolean.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FaceLook(ownerSeen=");
        sb.append(this.a);
        sb.append(", names=");
        sb.append(this.b);
        sb.append(", unknown=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
