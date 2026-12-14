package defpackage;

/* JADX INFO: renamed from: Bi1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0140Bi1 extends AbstractC0348Di1 {
    public final int a;
    public final String b;
    public final int c;
    public final boolean d;

    public C0140Bi1(int i, int i2, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0140Bi1)) {
            return false;
        }
        C0140Bi1 c0140Bi1 = (C0140Bi1) obj;
        return this.a == c0140Bi1.a && AbstractC2894ag3.b(this.b, c0140Bi1.b) && this.c == c0140Bi1.c && this.d == c0140Bi1.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC0707Gu0.q(this.c, AbstractC9355yo2.d(Integer.hashCode(this.a) * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Lost(code=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", httpCode=");
        sb.append(this.c);
        sb.append(", wasReady=");
        return PU1.e(sb, this.d, ")");
    }
}
