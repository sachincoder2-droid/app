package defpackage;

/* JADX INFO: renamed from: Dq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0381Dq2 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;

    public C0381Dq2(int i, int i2, String str, String str2, String str3) {
        str = (i2 & 2) != 0 ? "" : str;
        str2 = (i2 & 4) != 0 ? "" : str2;
        str3 = (i2 & 8) != 0 ? "" : str3;
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0381Dq2)) {
            return false;
        }
        C0381Dq2 c0381Dq2 = (C0381Dq2) obj;
        return this.a == c0381Dq2.a && AbstractC2894ag3.b(this.b, c0381Dq2.b) && AbstractC2894ag3.b(this.c, c0381Dq2.c) && AbstractC2894ag3.b(this.d, c0381Dq2.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC0094Ax.C(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Step(kind=");
        int i = this.a;
        if (i == 1) {
            str = "DIRECT";
        } else if (i != 2) {
            str = i != 3 ? "null" : "QUICK_SETTINGS";
        } else {
            str = "PAGE";
        }
        sb.append(str);
        sb.append(", action=");
        sb.append(this.b);
        sb.append(", pkg=");
        sb.append(this.c);
        sb.append(", cls=");
        return NK.h(sb, this.d, ")");
    }
}
