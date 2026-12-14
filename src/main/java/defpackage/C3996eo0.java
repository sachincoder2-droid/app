package defpackage;

/* JADX INFO: renamed from: eo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3996eo0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3996eo0(float f, Object obj, int i) {
        super(1);
        this.P = i;
        this.Q = f;
        this.R = obj;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                float f = this.Q;
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.R;
                C7398rW2 c7398rW2H = interfaceC2990b30.H();
                long jC = c7398rW2H.C();
                c7398rW2H.t().o();
                try {
                    ((LW1) c7398rW2H.P).J(f, f, 0L);
                    interfaceC0139Bi0.k(interfaceC2990b30);
                    return UG2.a;
                } finally {
                    AbstractC3708dj.p(c7398rW2H, jC);
                }
            case 1:
                InterfaceC2990b30 interfaceC2990b31 = (InterfaceC2990b30) obj;
                int iD = (int) C2088Ub2.d(interfaceC2990b31.d());
                int iB = (int) C2088Ub2.b(interfaceC2990b31.d());
                for (int i = 0; i < 9; i++) {
                    C3773dz1 c3773dz1 = (C3773dz1) this.R;
                    float fB = (((((i % 3) * 2) + 1) / 6.0f) * c3773dz1.b()) + c3773dz1.a;
                    float fA = ((((((i / 3) * 2) + 1) / 6.0f) * c3773dz1.a()) + c3773dz1.b) * iB;
                    C4506gi.a.a();
                    interfaceC2990b31.G(C8427vM.b(0.8f, C4506gi.c().k), this.Q, (120 & 4) != 0 ? interfaceC2990b31.b0() : R73.a(fB * iD, fA), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                }
                return UG2.a;
            case 2:
                long j = ((C2088Ub2) obj).a;
                float fD = C2088Ub2.d(j);
                float f2 = this.Q;
                float f3 = fD * f2;
                float fB2 = C2088Ub2.b(j) * f2;
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.R;
                if (C2088Ub2.d(((C2088Ub2) interfaceC6123mk1.getValue()).a) != f3 || C2088Ub2.b(((C2088Ub2) interfaceC6123mk1.getValue()).a) != fB2) {
                    interfaceC6123mk1.setValue(new C2088Ub2(AbstractC4986iW.a(f3, fB2)));
                }
                return UG2.a;
            default:
                long jLongValue = ((Number) obj).longValue();
                OE2 oe2 = (OE2) this.R;
                if (!oe2.g()) {
                    C8590vy1 c8590vy1 = oe2.g;
                    if (c8590vy1.h() == Long.MIN_VALUE) {
                        c8590vy1.i(jLongValue);
                        oe2.a.a.setValue(Boolean.TRUE);
                    }
                    long jH = jLongValue - c8590vy1.h();
                    float f4 = this.Q;
                    if (f4 != 0.0f) {
                        jH = AbstractC7404rY0.m(jH / ((double) f4));
                    }
                    if (oe2.b == null) {
                        oe2.f.i(jH);
                    }
                    oe2.h(jH, f4 == 0.0f);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3996eo0(Object obj, float f, int i) {
        super(1);
        this.P = i;
        this.R = obj;
        this.Q = f;
    }
}
