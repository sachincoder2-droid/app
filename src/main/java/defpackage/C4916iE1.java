package defpackage;

/* JADX INFO: renamed from: iE1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4916iE1 implements InterfaceC2483Xw1 {
    public final InterfaceC2877ad1 O;
    public final FR0 P;

    public C4916iE1(InterfaceC2877ad1 interfaceC2877ad1, FR0 fr0) {
        this.O = interfaceC2877ad1;
        this.P = fr0;
    }

    @Override // defpackage.InterfaceC2483Xw1
    public final boolean D() {
        return this.P.F0().J();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4916iE1)) {
            return false;
        }
        C4916iE1 c4916iE1 = (C4916iE1) obj;
        return AbstractC2894ag3.b(this.O, c4916iE1.O) && AbstractC2894ag3.b(this.P, c4916iE1.P);
    }

    public final int hashCode() {
        return this.P.hashCode() + (this.O.hashCode() * 31);
    }

    public final String toString() {
        return "PlaceableResult(result=" + this.O + ", placeable=" + this.P + ')';
    }
}
