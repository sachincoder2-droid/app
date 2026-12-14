package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class D10 extends I10 {
    public final int a;
    public final String b;

    public D10(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D10)) {
            return false;
        }
        D10 d10 = (D10) obj;
        return this.a == d10.a && AbstractC2894ag3.b(this.b, d10.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(reason=");
        sb.append(NK.q(this.a));
        sb.append(", message=");
        return NK.h(sb, this.b, ")");
    }
}
