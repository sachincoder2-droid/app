package defpackage;

import java.util.List;

/* JADX INFO: renamed from: kU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5512kU {
    public final List a;
    public final List b;
    public final String c;

    public C5512kU(String str, List list, List list2) {
        this.a = list;
        this.b = list2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5512kU)) {
            return false;
        }
        C5512kU c5512kU = (C5512kU) obj;
        return AbstractC2894ag3.b(this.a, c5512kU.a) && AbstractC2894ag3.b(this.b, c5512kU.b) && AbstractC2894ag3.b(this.c, c5512kU.c);
    }

    public final int hashCode() {
        int iE = AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Proposal(facts=");
        sb.append(this.a);
        sb.append(", card=");
        sb.append(this.b);
        sb.append(", summary=");
        return NK.h(sb, this.c, ")");
    }
}
