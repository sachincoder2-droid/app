package defpackage;

/* JADX INFO: renamed from: No2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1412No2 extends O63 {
    public final String c;
    public final int d;
    public final boolean e;
    public final String f;

    public C1412No2(int i, String str, String str2, boolean z) {
        this.c = str;
        this.d = i;
        this.e = z;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1412No2)) {
            return false;
        }
        C1412No2 c1412No2 = (C1412No2) obj;
        return AbstractC2894ag3.b(this.c, c1412No2.c) && this.d == c1412No2.d && this.e == c1412No2.e && AbstractC2894ag3.b(this.f, c1412No2.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC7055qD2.i(AbstractC0707Gu0.j(this.d, this.c.hashCode() * 31, 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Send(text=");
        sb.append(this.c);
        sb.append(", kind=");
        sb.append(AbstractC9355yo2.q(this.d));
        sb.append(", owner=");
        sb.append(this.e);
        sb.append(", note=");
        return NK.h(sb, this.f, ")");
    }
}
