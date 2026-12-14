package defpackage;

/* JADX INFO: renamed from: jQ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5231jQ2 {
    public final C5499kQ2 a;
    public final String b;

    public C5231jQ2(C5499kQ2 c5499kQ2, String str) {
        this.a = c5499kQ2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5231jQ2)) {
            return false;
        }
        C5231jQ2 c5231jQ2 = (C5231jQ2) obj;
        return AbstractC2894ag3.b(this.a, c5231jQ2.a) && AbstractC2894ag3.b(this.b, c5231jQ2.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "Rolled(state=" + this.a + ", summary=" + this.b + ")";
    }
}
