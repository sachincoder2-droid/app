package defpackage;

/* JADX INFO: renamed from: d8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3549d8 extends E93 {
    public final int b;
    public final String c;

    public C3549d8(int i, String str) {
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3549d8)) {
            return false;
        }
        C3549d8 c3549d8 = (C3549d8) obj;
        return this.b == c3549d8.b && AbstractC2894ag3.b(this.c, c3549d8.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (AbstractC0094Ax.C(this.b) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Unusable(fault=");
        int i = this.b;
        if (i == 1) {
            str = "MISSING";
        } else if (i != 2) {
            str = i != 3 ? "null" : "INCOMPLETE";
        } else {
            str = "TOO_OLD";
        }
        sb.append(str);
        sb.append(", detail=");
        return NK.h(sb, this.c, ")");
    }
}
