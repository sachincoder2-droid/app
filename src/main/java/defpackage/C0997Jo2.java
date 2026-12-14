package defpackage;

/* JADX INFO: renamed from: Jo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0997Jo2 extends L63 {
    public final int b;
    public final boolean c;
    public final String d;
    public final String e;

    public C0997Jo2(int i, String str, String str2, boolean z) {
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0997Jo2)) {
            return false;
        }
        C0997Jo2 c0997Jo2 = (C0997Jo2) obj;
        return this.b == c0997Jo2.b && this.c == c0997Jo2.c && AbstractC2894ag3.b(this.d, c0997Jo2.d) && AbstractC2894ag3.b(this.e, c0997Jo2.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC0094Ax.C(this.b) * 31, 31, this.c), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Answer(kind=");
        sb.append(AbstractC9355yo2.q(this.b));
        sb.append(", owner=");
        sb.append(this.c);
        sb.append(", note=");
        sb.append(this.d);
        sb.append(", reply=");
        return NK.h(sb, this.e, ")");
    }
}
