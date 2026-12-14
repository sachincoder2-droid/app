package defpackage;

/* JADX INFO: renamed from: tK2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7886tK2 implements InterfaceC8422vK2 {
    public final String a;
    public final int b;
    public final String c;

    public C7886tK2(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7886tK2)) {
            return false;
        }
        C7886tK2 c7886tK2 = (C7886tK2) obj;
        return AbstractC2894ag3.b(this.a, c7886tK2.a) && this.b == c7886tK2.b && AbstractC2894ag3.b(this.c, c7886tK2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Live(url=");
        sb.append(this.a);
        sb.append(", files=");
        sb.append(this.b);
        sb.append(", inspector=");
        return NK.h(sb, this.c, ")");
    }
}
