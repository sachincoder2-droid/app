package defpackage;

/* JADX INFO: renamed from: yy2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9395yy2 extends AbstractC0517Ey2 {
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public C9395yy2(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean a() {
        return this.c == 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9395yy2)) {
            return false;
        }
        C9395yy2 c9395yy2 = (C9395yy2) obj;
        return AbstractC2894ag3.b(this.a, c9395yy2.a) && AbstractC2894ag3.b(this.b, c9395yy2.b) && this.c == c9395yy2.c && this.d == c9395yy2.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC0707Gu0.q(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ran(stdout=");
        sb.append(this.a);
        sb.append(", stderr=");
        sb.append(this.b);
        sb.append(", exitCode=");
        sb.append(this.c);
        sb.append(", truncated=");
        return PU1.e(sb, this.d, ")");
    }
}
