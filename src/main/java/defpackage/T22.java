package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class T22 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ N22 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ InterfaceC5400k32 S;
    public final /* synthetic */ InterfaceC2793aJ0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T22(N22 n22, int i, int i2, InterfaceC5400k32 interfaceC5400k32, InterfaceC2793aJ0 interfaceC2793aJ0) {
        super(0);
        this.P = n22;
        this.Q = i;
        this.R = i2;
        this.S = interfaceC5400k32;
        this.T = interfaceC2793aJ0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        int iIntValue = ((Number) this.T.getValue()).intValue();
        InterfaceC5400k32 interfaceC5400k32 = this.S;
        boolean zA = interfaceC5400k32.a();
        boolean z = interfaceC5400k32.k() == 1;
        N22 n22 = this.P;
        GA2 ga2 = n22.f;
        int i = this.Q;
        long jL = ga2.l(i);
        int i2 = SA2.c;
        int i3 = (int) (jL >> 32);
        GA2 ga3 = n22.f;
        int iF = ga3.f(i3);
        C7994tj1 c7994tj1 = ga3.b;
        if (iF != iIntValue) {
            int i4 = c7994tj1.f;
            i3 = iIntValue >= i4 ? ga3.i(i4 - 1) : ga3.i(iIntValue);
        }
        int iE = (int) (jL & 4294967295L);
        if (ga3.f(iE) != iIntValue) {
            int i5 = c7994tj1.f;
            iE = iIntValue >= i5 ? ga3.e(i5 - 1, false) : ga3.e(iIntValue, false);
        }
        int i6 = this.R;
        if (i3 == i6) {
            return n22.a(iE);
        }
        if (iE == i6) {
            return n22.a(i3);
        }
        if (!(zA ^ z) ? i >= i3 : i > iE) {
            i3 = iE;
        }
        return n22.a(i3);
    }
}
