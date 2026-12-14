package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Q3 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ S72 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q3(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, S72 s72, int i) {
        super(0);
        this.P = i;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.T = s72;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.R.setValue(Boolean.TRUE);
                this.S.setValue(Boolean.FALSE);
                AbstractC5030if3.f(this.Q, null, 0, new E3(this.T, null), 3);
                synchronized (C1590Ph0.c) {
                    C2020Tk2 c2020Tk2 = C1590Ph0.d;
                    if (c2020Tk2 != null && c2020Tk2.c()) {
                        C1590Ph0.e = "orb_chosen";
                        c2020Tk2.g(null);
                    }
                }
                return UG2.a;
            default:
                Fh3.d(this.R, false);
                Fh3.c(this.S, false);
                AbstractC5030if3.f(this.Q, null, 0, new C6467o22(this.T, null), 3);
                return UG2.a;
        }
    }
}
