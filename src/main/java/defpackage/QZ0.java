package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class QZ0 extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ S72 P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ C3454cm1 S;
    public final /* synthetic */ C5398k30 T;
    public final /* synthetic */ InterfaceC0035Ai0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QZ0(S72 s72, WU wu, String str, C3454cm1 c3454cm1, C5398k30 c5398k30, C7121qU0 c7121qU0) {
        super(4);
        this.P = s72;
        this.Q = wu;
        this.R = str;
        this.S = c3454cm1;
        this.T = c5398k30;
        this.U = c7121qU0;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        ((Number) obj4).intValue();
        WU wu = this.Q;
        String str = this.R;
        C3454cm1 c3454cm1 = this.S;
        C5398k30 c5398k30 = this.T;
        MZ0 mz0 = new MZ0(wu, str, c3454cm1, c5398k30, 15);
        C2397Xb c2397Xb = new C2397Xb((C7121qU0) this.U, wu, str, c3454cm1, c5398k30);
        Dg3.d(this.P, mz0, c2397Xb, (C7639sQ) obj3, 8);
        return UG2.a;
    }
}
