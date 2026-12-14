package defpackage;

/* JADX INFO: renamed from: Xr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2461Xr extends AbstractC2941as {
    public final Q7 a;
    public final String b;

    public C2461Xr(Q7 q7, String str) {
        this.a = q7;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2461Xr)) {
            return false;
        }
        C2461Xr c2461Xr = (C2461Xr) obj;
        return AbstractC2894ag3.b(this.a, c2461Xr.a) && AbstractC2894ag3.b(this.b, c2461Xr.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GiveUp(failed=" + this.a + ", line=" + this.b + ")";
    }
}
