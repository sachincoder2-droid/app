package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: t5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7818t5 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ float P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC2232Vl2 R;
    public final /* synthetic */ InterfaceC2232Vl2 S;
    public final /* synthetic */ InterfaceC2232Vl2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7818t5(float f, boolean z, C9184yA0 c9184yA0, C9184yA0 c9184yA1, C9184yA0 c9184yA2) {
        super(1);
        this.P = f;
        this.Q = z;
        this.R = c9184yA0;
        this.S = c9184yA1;
        this.T = c9184yA2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws Throwable {
        long j;
        C7398rW2 c7398rW2;
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        float fC = interfaceC2990b30.C(this.P);
        float fFloatValue = 1.0f - (((Number) ((C9184yA0) this.R).R.getValue()).floatValue() * 0.25f);
        float f = fC * 0.08f;
        interfaceC2990b30.n(Qh3.b(1493436440), R73.a((0.5f - (0.21f * fFloatValue)) * fC, 0.9f * fC), AbstractC4986iW.a(0.42f * fC * fFloatValue, f), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
        if (this.Q) {
            float fFloatValue2 = ((Number) this.S.getValue()).floatValue();
            long jB0 = interfaceC2990b30.b0();
            C7398rW2 c7398rW2H = interfaceC2990b30.H();
            long jC = c7398rW2H.C();
            c7398rW2H.t().o();
            try {
                ((LW1) c7398rW2H.P).I(fFloatValue2, jB0);
                C4006eq2 c4006eq2 = new C4006eq2(9205357640488583168L, AbstractC6820pM.i(new C8427vM(Qh3.d(4282098687L)), new C8427vM(Qh3.d(4294930392L)), new C8427vM(Qh3.d(4287613951L)), new C8427vM(Qh3.d(4282098687L))), null);
                float f2 = 0.04f * fC;
                long jA = R73.a(f2, f2);
                float f3 = 0.92f * fC;
                j = jC;
                try {
                    interfaceC2990b30.z(c4006eq2, jA, AbstractC4986iW.a(f3, f3), 1.0f, new C8279un2(fC * 0.045f, 0.0f, 0, 0, null, 30), null, 3);
                    c7398rW2H.t().k();
                    c7398rW2H.W(j);
                    Iterator it = AbstractC6820pM.i(new C1935Sp1(R73.a(0.82f, 0.16f)), new C1935Sp1(R73.a(0.14f, 0.7f))).iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        int i2 = i + 1;
                        long j2 = ((C1935Sp1) it.next()).a;
                        float fFloatValue3 = ((i * 0.5f) + ((Number) this.T.getValue()).floatValue()) % 1.0f;
                        if (fFloatValue3 >= 0.5f) {
                            fFloatValue3 = 1.0f - fFloatValue3;
                        }
                        float f4 = fFloatValue3 * 2.0f;
                        float f5 = f4 + 0.5f;
                        interfaceC2990b30.G(C8427vM.b(f4, C8427vM.d), 0.035f * fC * f5, (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(C1935Sp1.e(j2) * fC, C1935Sp1.f(j2) * fC), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                        interfaceC2990b30.G(C8427vM.b(f4 * 0.4f, Qh3.d(4287613951L)), f * f5, (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(C1935Sp1.e(j2) * fC, C1935Sp1.f(j2) * fC), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                        i = i2;
                    }
                } catch (Throwable th) {
                    th = th;
                    c7398rW2 = c7398rW2H;
                    AbstractC3708dj.p(c7398rW2, j);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                j = jC;
                c7398rW2 = c7398rW2H;
            }
        }
        return UG2.a;
    }
}
