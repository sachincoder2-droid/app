package defpackage;

/* JADX INFO: renamed from: Py2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1660Py2 {
    public final int a;
    public final String b;

    public C1660Py2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1660Py2)) {
            return false;
        }
        C1660Py2 c1660Py2 = (C1660Py2) obj;
        return this.a == c1660Py2.a && AbstractC2894ag3.b(this.b, c1660Py2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Check(verdict=");
        int i = this.a;
        if (i != 1) {
            str = i != 2 ? "null" : "CONFIRM";
        } else {
            str = "SAFE";
        }
        sb.append(str);
        sb.append(", why=");
        return NK.h(sb, this.b, ")");
    }
}
