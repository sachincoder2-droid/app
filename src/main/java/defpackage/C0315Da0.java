package defpackage;

/* JADX INFO: renamed from: Da0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0315Da0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ YQ0 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ InterfaceC2232Vl2 S;
    public final /* synthetic */ InterfaceC2232Vl2 T;
    public final /* synthetic */ InterfaceC2232Vl2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0315Da0(YQ0 yq0, long j, long j2, C9184yA0 c9184yA0, InterfaceC2232Vl2 interfaceC2232Vl2, C9184yA0 c9184yA1) {
        super(1);
        this.P = yq0;
        this.Q = j;
        this.R = j2;
        this.S = c9184yA0;
        this.T = interfaceC2232Vl2;
        this.U = c9184yA1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        long jB;
        long j;
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        float fD = C2088Ub2.d(interfaceC2990b30.d()) * 0.66f;
        float fB = C2088Ub2.b(interfaceC2990b30.d()) * 0.62f;
        C6298nP1 c6298nP1B = Mf3.b(R73.a((C2088Ub2.d(interfaceC2990b30.d()) - fD) / 2.0f, ((C2088Ub2.b(interfaceC2990b30.d()) - fB) / 2.0f) - (C2088Ub2.b(interfaceC2990b30.d()) * 0.03f)), AbstractC4986iW.a(fD, fB));
        C1461Ob c1461ObA = AbstractC7148qa3.a();
        c1461ObA.l(1);
        InterfaceC0620Fy1.b(c1461ObA, Mf3.b(0L, interfaceC2990b30.d()));
        InterfaceC0620Fy1.a(c1461ObA, c6298nP1B);
        InterfaceC2990b30.Q(interfaceC2990b30, c1461ObA, C8427vM.b(0.45f, C8427vM.b), null, 60);
        YQ0 yq0 = this.P;
        int iOrdinal = yq0.a.ordinal();
        long j2 = this.R;
        if (iOrdinal != 3) {
            long j3 = this.Q;
            if (iOrdinal == 4) {
                jB = j3;
            } else if (iOrdinal != 5) {
                jB = yq0.b == 5 ? C8427vM.b(0.8f, j3) : j2;
            } else {
                jB = C8427vM.b(0.5f, C8427vM.d);
            }
        } else {
            jB = AbstractC0419Ea0.a;
        }
        interfaceC2990b30.n(jB, c6298nP1B.f(), c6298nP1B.e(), 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(interfaceC2990b30.C(3), 0.0f, 0, 0, null, 30), null, 3);
        EnumC1651Pw1 enumC1651Pw1 = yq0.a;
        if (enumC1651Pw1.a()) {
            j = j2;
        } else {
            float fFloatValue = (((Number) this.S.getValue()).floatValue() * c6298nP1B.d()) + c6298nP1B.b;
            float f = 8;
            j = j2;
            interfaceC2990b30.y(C8427vM.b(0.35f, j2), R73.a(interfaceC2990b30.C(f) + c6298nP1B.a, fFloatValue), R73.a(c6298nP1B.c - interfaceC2990b30.C(f), fFloatValue), interfaceC2990b30.C(2), (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
        }
        float f2 = 10;
        float f3 = 20;
        C6298nP1 c6298nP1B2 = Mf3.b(C1935Sp1.h(c6298nP1B.f(), R73.a(interfaceC2990b30.C(f2), interfaceC2990b30.C(f2))), AbstractC4986iW.a(interfaceC2990b30.C(f3) + c6298nP1B.g(), interfaceC2990b30.C(f3) + c6298nP1B.d()));
        float f4 = 5;
        interfaceC2990b30.j0(C8427vM.b(0.15f, C8427vM.d), -90.0f, 360.0f, c6298nP1B2.f(), c6298nP1B2.e(), 1.0f, new C8279un2(interfaceC2990b30.C(f4), 0.0f, 1, 0, null, 26), null, 3);
        InterfaceC2232Vl2 interfaceC2232Vl2 = this.T;
        if (((Number) interfaceC2232Vl2.getValue()).floatValue() > 0.0f) {
            interfaceC2990b30.j0(enumC1651Pw1 == EnumC1651Pw1.R ? AbstractC0419Ea0.a : j, -90.0f, ((Number) interfaceC2232Vl2.getValue()).floatValue() * 360.0f, c6298nP1B2.f(), c6298nP1B2.e(), 1.0f, new C8279un2(interfaceC2990b30.C(f4), 0.0f, 1, 0, null, 26), null, 3);
        }
        if (enumC1651Pw1 == EnumC1651Pw1.Q) {
            C9184yA0 c9184yA0 = (C9184yA0) this.U;
            AbstractC0419Ea0.e(interfaceC2990b30, c6298nP1B, ((Number) c9184yA0.R.getValue()).floatValue(), this.R, R73.a(-1.0f, r13));
            AbstractC0419Ea0.e(interfaceC2990b30, c6298nP1B, ((Number) c9184yA0.R.getValue()).floatValue(), this.R, R73.a(1.0f, 0.0f));
        }
        return UG2.a;
    }
}
