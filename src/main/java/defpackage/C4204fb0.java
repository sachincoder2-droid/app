package defpackage;

/* JADX INFO: renamed from: fb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4204fb0 implements InterfaceC5008ib0 {
    public final int a;
    public final String b;

    public C4204fb0(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4204fb0)) {
            return false;
        }
        C4204fb0 c4204fb0 = (C4204fb0) obj;
        return this.a == c4204fb0.a && AbstractC2894ag3.b(this.b, c4204fb0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(reason=");
        sb.append(AbstractC7055qD2.z(this.a));
        sb.append(", detail=");
        return NK.h(sb, this.b, ")");
    }
}
