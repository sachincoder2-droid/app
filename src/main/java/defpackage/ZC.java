package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ZC {
    public final boolean a;
    public final List b;

    public ZC(List list, boolean z) {
        this.a = z;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZC)) {
            return false;
        }
        ZC zc = (ZC) obj;
        return this.a == zc.a && AbstractC2894ag3.b(this.b, zc.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shortlist(direct=");
        sb.append(this.a);
        sb.append(", shown=");
        return AbstractC3708dj.m(sb, this.b, ")");
    }
}
