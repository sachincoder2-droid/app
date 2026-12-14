package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AX0 {
    public final int a;
    public final int b;
    public final int c;

    public AX0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public static AX0 a(AX0 ax0, int i, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = ax0.a;
        }
        if ((i4 & 2) != 0) {
            i2 = ax0.b;
        }
        if ((i4 & 4) != 0) {
            i3 = ax0.c;
        }
        ax0.getClass();
        return new AX0(i, i2, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AX0)) {
            return false;
        }
        AX0 ax0 = (AX0) obj;
        return this.a == ax0.a && this.b == ax0.b && this.c == ax0.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Values(hotLeadScore=");
        sb.append(this.a);
        sb.append(", leadsDropPct=");
        sb.append(this.b);
        sb.append(", cplRisePct=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
