package defpackage;

/* JADX INFO: renamed from: wF1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8669wF1 {
    public final C6794pF1 a;
    public final C5454kF1 b;

    public C8669wF1(C6794pF1 c6794pF1, C5454kF1 c5454kF1) {
        this.a = c6794pF1;
        this.b = c5454kF1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8669wF1)) {
            return false;
        }
        C8669wF1 c8669wF1 = (C8669wF1) obj;
        return AbstractC2894ag3.b(this.b, c8669wF1.b) && AbstractC2894ag3.b(this.a, c8669wF1.a);
    }

    public final int hashCode() {
        C6794pF1 c6794pF1 = this.a;
        int iHashCode = (c6794pF1 != null ? c6794pF1.hashCode() : 0) * 31;
        C5454kF1 c5454kF1 = this.b;
        return iHashCode + (c5454kF1 != null ? c5454kF1.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.a + ", paragraphSyle=" + this.b + ')';
    }
}
