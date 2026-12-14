package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IE2 implements InterfaceC2232Vl2 {
    public final ME2 O;
    public InterfaceC0139Bi0 P;
    public InterfaceC0139Bi0 Q;
    public final /* synthetic */ JE2 R;

    public IE2(JE2 je2, ME2 me2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) {
        this.R = je2;
        this.O = me2;
        this.P = interfaceC0139Bi0;
        this.Q = interfaceC0139Bi1;
    }

    public final void c(KE2 ke2) {
        Object objK = this.Q.k(ke2.c());
        boolean zG = this.R.c.g();
        ME2 me2 = this.O;
        if (zG) {
            me2.f(this.Q.k(ke2.a()), objK, (InterfaceC1262Md0) this.P.k(ke2));
        } else {
            me2.g(objK, (InterfaceC1262Md0) this.P.k(ke2));
        }
    }

    @Override // defpackage.InterfaceC2232Vl2
    public final Object getValue() {
        c(this.R.c.f());
        return this.O.V.getValue();
    }
}
