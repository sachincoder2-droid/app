package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SJ implements WJ {
    public final RJ a;
    public final int b;

    public SJ(RJ rj, int i) {
        this.a = rj;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SJ)) {
            return false;
        }
        SJ sj = (SJ) obj;
        return AbstractC2894ag3.b(this.a, sj.a) && this.b == sj.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Continue(pending=" + this.a + ", gained=" + this.b + ")";
    }
}
