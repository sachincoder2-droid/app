package defpackage;

/* JADX INFO: renamed from: g22, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4325g22 {
    public final int a;
    public final String b;

    public /* synthetic */ C4325g22(int i) {
        this(i, "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4325g22)) {
            return false;
        }
        C4325g22 c4325g22 = (C4325g22) obj;
        return this.a == c4325g22.a && AbstractC2894ag3.b(this.b, c4325g22.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("SeatRef(kind=");
        int i = this.a;
        if (i == 1) {
            str = "HIM";
        } else if (i != 2) {
            str = i != 3 ? "null" : "FRIEND";
        } else {
            str = "HER";
        }
        sb.append(str);
        sb.append(", name=");
        return NK.h(sb, this.b, ")");
    }

    public C4325g22(int i, String str) {
        this.a = i;
        this.b = str;
    }
}
