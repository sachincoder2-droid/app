package defpackage;

/* JADX INFO: renamed from: Zv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2687Zv1 extends AbstractC2959aw1 {
    public final PW1 a;
    public final C1461Ob b;

    public C2687Zv1(PW1 pw1) {
        C1461Ob c1461ObA;
        this.a = pw1;
        if (Ug3.e(pw1)) {
            c1461ObA = null;
        } else {
            c1461ObA = AbstractC7148qa3.a();
            InterfaceC0620Fy1.c(c1461ObA, pw1);
        }
        this.b = c1461ObA;
    }

    @Override // defpackage.AbstractC2959aw1
    public final C6298nP1 a() {
        PW1 pw1 = this.a;
        return new C6298nP1(pw1.a, pw1.b, pw1.c, pw1.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2687Zv1) {
            return AbstractC2894ag3.b(this.a, ((C2687Zv1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
