package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: dC2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3570dC2 {
    public final List a;
    public final int b;
    public final List c;

    public C3570dC2(ArrayList arrayList, int i, ArrayList arrayList2) {
        this.a = arrayList;
        this.b = i;
        this.c = arrayList2;
    }

    public final int a() {
        return this.b;
    }

    public final List b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3570dC2)) {
            return false;
        }
        C3570dC2 c3570dC2 = (C3570dC2) obj;
        return AbstractC2894ag3.b(this.a, c3570dC2.a) && this.b == c3570dC2.b && AbstractC2894ag3.b(this.c, c3570dC2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Cancelled(owedNames=");
        sb.append(this.a);
        sb.append(", alreadyAnswered=");
        sb.append(this.b);
        sb.append(", owedIds=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
