package defpackage;

/* JADX INFO: renamed from: oB1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6510oB1 {
    public final int a;
    public final String b;

    public C6510oB1(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6510oB1)) {
            return false;
        }
        C6510oB1 c6510oB1 = (C6510oB1) obj;
        return this.a == c6510oB1.a && AbstractC2894ag3.b(this.b, c6510oB1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Fix(page=");
        int i = this.a;
        if (i == 1) {
            str = "ACCESSIBILITY";
        } else if (i != 2) {
            str = i != 3 ? "null" : "PERMISSIONS";
        } else {
            str = "NOTIFICATION_ACCESS";
        }
        sb.append(str);
        sb.append(", switch=");
        return NK.h(sb, this.b, ")");
    }
}
