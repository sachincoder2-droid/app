package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CU2 extends AbstractC8785wg3 {
    public final String a;
    public final int b;
    public final int c;

    public CU2(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CU2)) {
            return false;
        }
        CU2 cu2 = (CU2) obj;
        return AbstractC2894ag3.b(this.a, cu2.a) && this.b == cu2.b && this.c == cu2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Joined(why=");
        sb.append(this.a);
        sb.append(", frags=");
        sb.append(this.b);
        sb.append(", unsure=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
