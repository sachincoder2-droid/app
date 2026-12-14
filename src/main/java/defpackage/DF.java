package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DF {
    public final AbstractC3969eh3 a;
    public final YF b;
    public final AI c;

    public DF(AbstractC3969eh3 abstractC3969eh3, YF yf, AI ai) {
        this.a = abstractC3969eh3;
        this.b = yf;
        this.c = ai;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DF)) {
            return false;
        }
        DF df = (DF) obj;
        return AbstractC2894ag3.b(this.a, df.a) && AbstractC2894ag3.b(this.b, df.b) && AbstractC2894ag3.b(this.c, df.c);
    }

    public final int hashCode() {
        AbstractC3969eh3 abstractC3969eh3 = this.a;
        int iHashCode = (abstractC3969eh3 == null ? 0 : abstractC3969eh3.hashCode()) * 31;
        YF yf = this.b;
        int iHashCode2 = (iHashCode + (yf == null ? 0 : yf.hashCode())) * 31;
        AI ai = this.c;
        return iHashCode2 + (ai != null ? ai.hashCode() : 0);
    }

    public final String toString() {
        return "MoveResult(failure=" + this.a + ", prepared=" + this.b + ", described=" + this.c + ")";
    }
}
