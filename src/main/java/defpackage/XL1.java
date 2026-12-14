package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XL1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ long P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XL1(int i, long j) {
        super(1);
        this.P = j;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        float fMin = Math.min(interfaceC2990b30.C(UL1.d), C2088Ub2.b(interfaceC2990b30.d()));
        float fB = (C2088Ub2.b(interfaceC2990b30.d()) - fMin) / 2;
        boolean zA = AbstractC7291r63.a(this.Q, 1);
        long j = this.P;
        if (zA) {
            float f = fMin / 2.0f;
            interfaceC2990b30.G(j, f, (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a((C2088Ub2.d(interfaceC2990b30.d()) - f) - fB, C2088Ub2.b(interfaceC2990b30.d()) / 2.0f), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
        } else {
            InterfaceC2990b30.e0(interfaceC2990b30, j, R73.a((C2088Ub2.d(interfaceC2990b30.d()) - fMin) - fB, (C2088Ub2.b(interfaceC2990b30.d()) - fMin) / 2.0f), AbstractC4986iW.a(fMin, fMin), 0.0f, null, 120);
        }
        return UG2.a;
    }
}
