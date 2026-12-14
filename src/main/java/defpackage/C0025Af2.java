package defpackage;

/* JADX INFO: renamed from: Af2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0025Af2 {
    public final AbstractC6726p03 a;
    public final C2312Wf2 b;

    public C0025Af2(AbstractC6726p03 abstractC6726p03, C2312Wf2 c2312Wf2) {
        this.a = abstractC6726p03;
        this.b = c2312Wf2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0025Af2)) {
            return false;
        }
        C0025Af2 c0025Af2 = (C0025Af2) obj;
        return AbstractC2894ag3.b(this.a, c0025Af2.a) && AbstractC2894ag3.b(this.b, c0025Af2.b);
    }

    public final int hashCode() {
        AbstractC6726p03 abstractC6726p03 = this.a;
        int iHashCode = (abstractC6726p03 == null ? 0 : abstractC6726p03.hashCode()) * 31;
        C2312Wf2 c2312Wf2 = this.b;
        return iHashCode + (c2312Wf2 != null ? c2312Wf2.hashCode() : 0);
    }

    public final String toString() {
        return "RollResult(failure=" + this.a + ", ready=" + this.b + ")";
    }
}
