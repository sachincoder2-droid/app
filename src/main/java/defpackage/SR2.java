package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SR2 extends TR2 {
    public final GS2 a;
    public final C4973iS2 b;

    public SR2(C4973iS2 c4973iS2, GS2 gs2) {
        this.a = gs2;
        this.b = c4973iS2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SR2)) {
            return false;
        }
        SR2 sr2 = (SR2) obj;
        return AbstractC2894ag3.b(this.a, sr2.a) && AbstractC2894ag3.b(this.b, sr2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ok(snap=" + this.a + ", el=" + this.b + ")";
    }
}
