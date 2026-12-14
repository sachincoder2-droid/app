package defpackage;

/* JADX INFO: renamed from: xH2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8946xH2 extends AH2 {
    public final int a;
    public final String b;

    public C8946xH2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8946xH2)) {
            return false;
        }
        C8946xH2 c8946xH2 = (C8946xH2) obj;
        return this.a == c8946xH2.a && AbstractC2894ag3.b(this.b, c8946xH2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(reason=");
        sb.append(AbstractC7055qD2.x(this.a));
        sb.append(", detail=");
        return NK.h(sb, this.b, ")");
    }
}
