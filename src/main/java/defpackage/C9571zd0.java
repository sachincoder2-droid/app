package defpackage;

/* JADX INFO: renamed from: zd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9571zd0 {
    public final int a;
    public final boolean b;
    public final String c;

    public C9571zd0(String str, int i, boolean z) {
        this.a = i;
        this.b = z;
        this.c = str;
    }

    public final boolean a() {
        return this.a == 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9571zd0)) {
            return false;
        }
        C9571zd0 c9571zd0 = (C9571zd0) obj;
        return this.a == c9571zd0.a && this.b == c9571zd0.b && AbstractC2894ag3.b(this.c, c9571zd0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC7055qD2.i(AbstractC0094Ax.C(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Verdict(kind=");
        int i = this.a;
        if (i == 1) {
            str = "FINAL";
        } else if (i != 2) {
            str = i != 3 ? "null" : "GOOGLE_SIGN_IN";
        } else {
            str = "ORDINARY";
        }
        sb.append(str);
        sb.append(", ask=");
        sb.append(this.b);
        sb.append(", why=");
        return NK.h(sb, this.c, ")");
    }
}
