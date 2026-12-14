package defpackage;

/* JADX INFO: renamed from: Nt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1430Nt0 implements InterfaceC1846Rt0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;

    public C1430Nt0(String str, int i, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1430Nt0)) {
            return false;
        }
        C1430Nt0 c1430Nt0 = (C1430Nt0) obj;
        return AbstractC2894ag3.b(this.a, c1430Nt0.a) && AbstractC2894ag3.b(this.b, c1430Nt0.b) && AbstractC2894ag3.b(this.c, c1430Nt0.c) && AbstractC2894ag3.b(this.d, c1430Nt0.d) && this.e == c1430Nt0.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ok(id=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", firmware=");
        sb.append(this.d);
        sb.append(", channels=");
        return AbstractC3708dj.l(sb, this.e, ")");
    }
}
