package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EO2 extends GO2 {
    public final int a;
    public final String b;

    public EO2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EO2)) {
            return false;
        }
        EO2 eo2 = (EO2) obj;
        return this.a == eo2.a && AbstractC2894ag3.b(this.b, eo2.b);
    }

    public final int hashCode() {
        int i = this.a;
        return this.b.hashCode() + ((i == 0 ? 0 : AbstractC0094Ax.C(i)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotAsked(would=");
        sb.append(AbstractC7055qD2.w(this.a));
        sb.append(", why=");
        return NK.h(sb, this.b, ")");
    }

    public /* synthetic */ EO2(String str, int i) {
        this(0, (i & 2) != 0 ? "" : str);
    }
}
