package defpackage;

/* JADX INFO: renamed from: sD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7589sD1 {
    public final C7857tD1 a;
    public final int b;
    public final int c;
    public final String d;

    public C7589sD1(C7857tD1 c7857tD1, int i, int i2, String str) {
        this.a = c7857tD1;
        this.b = i;
        this.c = i2;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7589sD1)) {
            return false;
        }
        C7589sD1 c7589sD1 = (C7589sD1) obj;
        return AbstractC2894ag3.b(this.a, c7589sD1.a) && this.b == c7589sD1.b && this.c == c7589sD1.c && AbstractC2894ag3.b(this.d, c7589sD1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Sent(who=");
        sb.append(this.a);
        sb.append(", ok=");
        sb.append(this.b);
        sb.append(", failed=");
        sb.append(this.c);
        sb.append(", firstError=");
        return NK.h(sb, this.d, ")");
    }
}
