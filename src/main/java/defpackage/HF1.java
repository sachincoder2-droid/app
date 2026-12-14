package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HF1 {
    public final int a;
    public final long b;
    public final String c;

    public HF1(int i, int i2, long j, String str) {
        j = (i2 & 2) != 0 ? 0L : j;
        str = (i2 & 4) != 0 ? "" : str;
        this.a = i;
        this.b = j;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HF1)) {
            return false;
        }
        HF1 hf1 = (HF1) obj;
        return this.a == hf1.a && this.b == hf1.b && AbstractC2894ag3.b(this.c, hf1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + PU1.b(this.b, AbstractC0094Ax.C(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConnState(conn=");
        sb.append(AbstractC2951au1.o(this.a));
        sb.append(", retryAtMs=");
        sb.append(this.b);
        sb.append(", reason=");
        return NK.h(sb, this.c, ")");
    }
}
