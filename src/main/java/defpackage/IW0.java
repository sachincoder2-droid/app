package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class IW0 {
    public final DW0 a;
    public final boolean b;
    public final boolean c;
    public final String d;
    public final String e;
    public final List f;
    public final boolean g;

    public IW0(DW0 dw0, boolean z, boolean z2, String str, String str2, List list, boolean z3) {
        this.a = dw0;
        this.b = z;
        this.c = z2;
        this.d = str;
        this.e = str2;
        this.f = list;
        this.g = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IW0)) {
            return false;
        }
        IW0 iw0 = (IW0) obj;
        return AbstractC2894ag3.b(this.a, iw0.a) && this.b == iw0.b && this.c == iw0.c && AbstractC2894ag3.b(this.d, iw0.d) && AbstractC2894ag3.b(this.e, iw0.e) && AbstractC2894ag3.b(this.f, iw0.f) && this.g == iw0.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + AbstractC9355yo2.e(this.f, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b), 31, this.c), this.d, 31), this.e, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MarketingOutcome(job=");
        sb.append(this.a);
        sb.append(", success=");
        sb.append(this.b);
        sb.append(", partial=");
        sb.append(this.c);
        sb.append(", message=");
        sb.append(this.d);
        sb.append(", board=");
        sb.append(this.e);
        sb.append(", itemIds=");
        sb.append(this.f);
        sb.append(", deliveredInline=");
        return PU1.e(sb, this.g, ")");
    }
}
