package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class H32 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ C4335g42 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ float S;
    public final /* synthetic */ InterfaceC2232Vl2 T;
    public final /* synthetic */ InterfaceC2232Vl2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H32(boolean z, C4335g42 c4335g42, long j, float f, InterfaceC2232Vl2 interfaceC2232Vl2, C9184yA0 c9184yA0) {
        super(1);
        this.P = z;
        this.Q = c4335g42;
        this.R = j;
        this.S = f;
        this.T = interfaceC2232Vl2;
        this.U = c9184yA0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        long j;
        float f;
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        float fD = C2088Ub2.d(interfaceC2990b30.d()) * 0.62f;
        float fB = C2088Ub2.b(interfaceC2990b30.d()) * 0.56f;
        C6298nP1 c6298nP1B = Mf3.b(R73.a((C2088Ub2.d(interfaceC2990b30.d()) - fD) / 2.0f, (C2088Ub2.b(interfaceC2990b30.d()) * 0.44f) - (fB / 2.0f)), AbstractC4986iW.a(fD, fB));
        C1461Ob c1461ObA = AbstractC7148qa3.a();
        c1461ObA.l(1);
        InterfaceC0620Fy1.b(c1461ObA, Mf3.b(0L, interfaceC2990b30.d()));
        InterfaceC0620Fy1.a(c1461ObA, c6298nP1B);
        InterfaceC2990b30.Q(interfaceC2990b30, c1461ObA, C8427vM.b(0.3f, C8427vM.b), null, 60);
        boolean z = this.P;
        if (z) {
            j = S32.a;
            f = 0.9f;
        } else {
            j = C8427vM.d;
            f = 0.55f;
        }
        interfaceC2990b30.n(C8427vM.b(f, j), c6298nP1B.f(), c6298nP1B.e(), 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(interfaceC2990b30.C(3), 0.0f, 0, 0, null, 30), null, 3);
        if (z) {
            InterfaceC2232Vl2 interfaceC2232Vl2 = this.T;
            if (((Number) interfaceC2232Vl2.getValue()).floatValue() > 0.0f) {
                float f2 = 9;
                float f3 = 18;
                C6298nP1 c6298nP1B2 = Mf3.b(C1935Sp1.h(c6298nP1B.f(), R73.a(interfaceC2990b30.C(f2), interfaceC2990b30.C(f2))), AbstractC4986iW.a(interfaceC2990b30.C(f3) + c6298nP1B.g(), interfaceC2990b30.C(f3) + c6298nP1B.d()));
                interfaceC2990b30.j0(S32.a, -90.0f, 360.0f * ((Number) interfaceC2232Vl2.getValue()).floatValue(), c6298nP1B2.f(), c6298nP1B2.e(), 1.0f, new C8279un2(interfaceC2990b30.C(5), 0.0f, 1, 0, null, 26), null, 3);
            }
        }
        C4335g42 c4335g42 = this.Q;
        C2729a42 c2729a42 = c4335g42.c;
        if (c2729a42 != null) {
            EnumC2997b42 enumC2997b42 = EnumC2997b42.U;
            EnumC2997b42 enumC2997b43 = c4335g42.b;
            if (enumC2997b43 == enumC2997b42 || enumC2997b43 == EnumC2997b42.S || enumC2997b43 == EnumC2997b42.T) {
                float f4 = 1.0f;
                long jA = R73.a(C2088Ub2.d(interfaceC2990b30.d()) * (1.0f - c2729a42.a), C2088Ub2.b(interfaceC2990b30.d()) * c2729a42.b);
                long jH = C1935Sp1.h(c6298nP1B.c(), jA);
                float fB2 = AbstractC9316yf3.b((float) Math.sqrt((C1935Sp1.f(jH) * C1935Sp1.f(jH)) + (C1935Sp1.e(jH) * C1935Sp1.e(jH))), 1.0f);
                long jA2 = R73.a(C1935Sp1.e(jH) / fB2, C1935Sp1.f(jH) / fB2);
                float fC = interfaceC2990b30.C(14);
                int i = 0;
                int i2 = 3;
                while (i < i2) {
                    float fFloatValue = ((i / 3.0f) + ((Number) this.U.getValue()).floatValue()) % f4;
                    long jI = C1935Sp1.i(jA, C1935Sp1.j((interfaceC2990b30.C(36) * fFloatValue) + interfaceC2990b30.C(24), jA2));
                    float f5 = (f4 - fFloatValue) * 0.95f;
                    long j2 = C1935Sp1.j(-fC, jA2);
                    long j3 = jA2;
                    long j4 = C1935Sp1.j(fC, R73.a(-C1935Sp1.f(jA2), C1935Sp1.e(jA2)));
                    long j5 = this.R;
                    float f6 = 4;
                    interfaceC2990b30.y(C8427vM.b(f5, j5), jI, C1935Sp1.i(C1935Sp1.i(jI, j2), j4), interfaceC2990b30.C(f6), (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                    interfaceC2990b30.y(C8427vM.b(f5, j5), jI, C1935Sp1.h(C1935Sp1.i(jI, j2), j4), interfaceC2990b30.C(f6), (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                    i++;
                    jA2 = j3;
                    fC = fC;
                    i2 = 3;
                    jA = jA;
                    f4 = 1.0f;
                }
            }
        }
        float f7 = this.S;
        if (f7 > 0.0f) {
            InterfaceC2990b30.e0(interfaceC2990b30, C8427vM.b(f7, C8427vM.d), 0L, 0L, 0.0f, null, 126);
        }
        return UG2.a;
    }
}
