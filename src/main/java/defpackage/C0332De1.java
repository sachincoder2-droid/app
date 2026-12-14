package defpackage;

/* JADX INFO: renamed from: De1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0332De1 {
    public final String a;
    public final int b;
    public final boolean c;
    public final EnumC8437vO1 d;
    public final long e;
    public final boolean f;
    public final String g;

    public C0332De1(String str, int i, boolean z, EnumC8437vO1 enumC8437vO1, long j, boolean z2, String str2) {
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = enumC8437vO1;
        this.e = j;
        this.f = z2;
        this.g = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0332De1)) {
            return false;
        }
        C0332De1 c0332De1 = (C0332De1) obj;
        return AbstractC2894ag3.b(this.a, c0332De1.a) && this.b == c0332De1.b && this.c == c0332De1.c && this.d == c0332De1.d && this.e == c0332De1.e && this.f == c0332De1.f && AbstractC2894ag3.b(this.g, c0332De1.g);
    }

    public final int hashCode() {
        String str = this.a;
        return this.g.hashCode() + AbstractC7055qD2.i(PU1.b(this.e, (this.d.hashCode() + AbstractC7055qD2.i(AbstractC0707Gu0.q(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31, this.c)) * 31, 31), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Recall(note=");
        sb.append(this.a);
        sb.append(", hits=");
        sb.append(this.b);
        sb.append(", found=");
        sb.append(this.c);
        sb.append(", task=");
        sb.append(this.d);
        sb.append(", ms=");
        sb.append(this.e);
        sb.append(", late=");
        sb.append(this.f);
        sb.append(", mode=");
        return NK.h(sb, this.g, ")");
    }
}
