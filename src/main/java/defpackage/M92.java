package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class M92 extends N92 {
    public final int a;
    public final String b;
    public final boolean c;

    public M92(String str, int i, boolean z) {
        this.a = i;
        this.b = str;
        this.c = z;
    }

    public final boolean a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M92)) {
            return false;
        }
        M92 m92 = (M92) obj;
        return this.a == m92.a && AbstractC2894ag3.b(this.b, m92.b) && this.c == m92.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC9355yo2.d(Integer.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pick(index=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", exact=");
        return PU1.e(sb, this.c, ")");
    }
}
