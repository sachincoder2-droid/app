package defpackage;

/* JADX INFO: renamed from: Ll0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1191Ll0 extends Ma3 {
    public final C2646Zl0 a;
    public final int b;
    public final int c;

    public C1191Ll0(C2646Zl0 c2646Zl0, int i, int i2) {
        this.a = c2646Zl0;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1191Ll0)) {
            return false;
        }
        C1191Ll0 c1191Ll0 = (C1191Ll0) obj;
        return AbstractC2894ag3.b(this.a, c1191Ll0.a) && this.b == c1191Ll0.b && this.c == c1191Ll0.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(state=");
        sb.append(this.a);
        sb.append(", files=");
        sb.append(this.b);
        sb.append(", skipped=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
