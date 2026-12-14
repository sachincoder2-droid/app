package defpackage;

/* JADX INFO: renamed from: oS1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6578oS1 {
    public final int a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final String f;

    public C6578oS1(int i, int i2, String str, String str2, boolean z, boolean z2, boolean z3) {
        z = (i2 & 4) != 0 ? false : z;
        z2 = (i2 & 8) != 0 ? false : z2;
        z3 = (i2 & 16) != 0 ? false : z3;
        str2 = (i2 & 32) != 0 ? "" : str2;
        this.a = i;
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6578oS1)) {
            return false;
        }
        C6578oS1 c6578oS1 = (C6578oS1) obj;
        return this.a == c6578oS1.a && AbstractC2894ag3.b(this.b, c6578oS1.b) && this.c == c6578oS1.c && this.d == c6578oS1.d && this.e == c6578oS1.e && AbstractC2894ag3.b(this.f, c6578oS1.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC0094Ax.C(this.a) * 31, this.b, 31), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Plan(next=");
        int i = this.a;
        if (i == 1) {
            str = "SAVE";
        } else if (i != 2) {
            str = i != 3 ? "null" : "STOP";
        } else {
            str = "IN_APP";
        }
        sb.append(str);
        sb.append(", line=");
        sb.append(this.b);
        sb.append(", markLeft=");
        sb.append(this.c);
        sb.append(", markUpsell=");
        sb.append(this.d);
        sb.append(", markLimit=");
        sb.append(this.e);
        sb.append(", appGo=");
        return NK.h(sb, this.f, ")");
    }
}
