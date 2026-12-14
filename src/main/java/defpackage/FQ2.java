package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FQ2 {
    public final boolean a;
    public final boolean b;

    public FQ2(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FQ2)) {
            return false;
        }
        FQ2 fq2 = (FQ2) obj;
        return this.a == fq2.a && this.b == fq2.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Report(wasOurs=");
        sb.append(this.a);
        sb.append(", stillOurs=");
        return PU1.e(sb, this.b, ")");
    }
}
