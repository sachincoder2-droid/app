package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JH2 extends KH2 {
    public final int a;
    public final String b;

    public JH2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JH2)) {
            return false;
        }
        JH2 jh2 = (JH2) obj;
        return this.a == jh2.a && AbstractC2894ag3.b(this.b, jh2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Unreachable(cause=");
        sb.append(AbstractC7055qD2.y(this.a));
        sb.append(", detail=");
        return NK.h(sb, this.b, ")");
    }
}
