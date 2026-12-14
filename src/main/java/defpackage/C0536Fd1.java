package defpackage;

/* JADX INFO: renamed from: Fd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0536Fd1 implements InterfaceC0272Cp1 {
    public final KO0 O;
    public final InterfaceC0272Cp1 P;
    public int Q = -1;

    public C0536Fd1(C1807Rj1 c1807Rj1, O2 o2) {
        this.O = c1807Rj1;
        this.P = o2;
    }

    @Override // defpackage.InterfaceC0272Cp1
    public final void A(Object obj) {
        int i = this.Q;
        int i2 = this.O.g;
        if (i != i2) {
            this.Q = i2;
            this.P.A(obj);
        }
    }
}
