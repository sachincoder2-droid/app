package defpackage;

/* JADX INFO: renamed from: dc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3675dc1 implements InterfaceC6084mc1 {
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;

    public C3675dc1(String str, String str2, boolean z, boolean z2) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3675dc1)) {
            return false;
        }
        C3675dc1 c3675dc1 = (C3675dc1) obj;
        return AbstractC2894ag3.b(this.a, c3675dc1.a) && AbstractC2894ag3.b(this.b, c3675dc1.b) && this.c == c3675dc1.c && this.d == c3675dc1.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC7055qD2.i(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Live(name=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", created=");
        sb.append(this.c);
        sb.append(", unchanged=");
        return PU1.e(sb, this.d, ")");
    }
}
