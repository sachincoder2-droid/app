package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class M01 {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;

    public /* synthetic */ M01(int i, int i2, String str, String str2, boolean z) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (String) null, (i2 & 8) != 0 ? 0 : i, (i2 & 4) != 0 ? false : z);
    }

    public static M01 a(M01 m01, String str, String str2, boolean z, int i, String str3, int i2) {
        if ((i2 & 1) != 0) {
            str = m01.a;
        }
        String str4 = str;
        if ((i2 & 2) != 0) {
            str2 = m01.b;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            z = m01.c;
        }
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            i = m01.d;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            str3 = m01.e;
        }
        m01.getClass();
        return new M01(str4, str5, str3, i3, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M01)) {
            return false;
        }
        M01 m01 = (M01) obj;
        return AbstractC2894ag3.b(this.a, m01.a) && AbstractC2894ag3.b(this.b, m01.b) && this.c == m01.c && this.d == m01.d && AbstractC2894ag3.b(this.e, m01.e);
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.d, AbstractC7055qD2.i(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31, this.c), 31);
        String str = this.e;
        return iQ + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(url=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", loading=");
        sb.append(this.c);
        sb.append(", progress=");
        sb.append(this.d);
        sb.append(", error=");
        return NK.h(sb, this.e, ")");
    }

    public M01(String str, String str2, String str3, int i, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = str3;
    }
}
