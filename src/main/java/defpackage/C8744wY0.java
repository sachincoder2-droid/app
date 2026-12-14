package defpackage;

/* JADX INFO: renamed from: wY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8744wY0 {
    public final int a;
    public final String b;
    public final String c;

    public C8744wY0(String str, int i, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8744wY0)) {
            return false;
        }
        C8744wY0 c8744wY0 = (C8744wY0) obj;
        return this.a == c8744wY0.a && AbstractC2894ag3.b(this.b, c8744wY0.b) && AbstractC2894ag3.b(this.c, c8744wY0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(AbstractC0094Ax.C(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScrollOutcome(move=");
        sb.append(AbstractC7896tN0.o(this.a));
        sb.append(", how=");
        sb.append(this.b);
        sb.append(", target=");
        return NK.h(sb, this.c, ")");
    }
}
