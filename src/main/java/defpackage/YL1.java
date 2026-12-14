package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YL1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ InterfaceC0139Bi0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YL1(int i, float f, InterfaceC0035Ai0 interfaceC0035Ai0, long j, long j2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        super(1);
        this.P = i;
        this.Q = f;
        this.R = interfaceC0035Ai0;
        this.S = j;
        this.T = j2;
        this.U = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        float fB = C2088Ub2.b(interfaceC2990b30.d());
        boolean zA = AbstractC7291r63.a(this.P, 0);
        float fB0 = this.Q;
        if (!zA && C2088Ub2.b(interfaceC2990b30.d()) <= C2088Ub2.d(interfaceC2990b30.d())) {
            fB0 += interfaceC2990b30.B0(fB);
        }
        float fB1 = fB0 / interfaceC2990b30.B0(C2088Ub2.d(interfaceC2990b30.d()));
        float fFloatValue = ((Number) this.R.a()).floatValue();
        float fMin = Math.min(fFloatValue, fB1) + fFloatValue;
        if (fMin <= 1.0f) {
            AbstractC3341cM1.d(interfaceC2990b30, fMin, 1.0f, this.S, fB, this.P);
        }
        AbstractC3341cM1.d(interfaceC2990b30, 0.0f, fFloatValue, this.T, fB, this.P);
        this.U.k(interfaceC2990b30);
        return UG2.a;
    }
}
