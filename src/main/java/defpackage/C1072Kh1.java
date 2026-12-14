package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Kh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1072Kh1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ InterfaceC2232Vl2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1072Kh1(long j, InterfaceC2232Vl2 interfaceC2232Vl2, int i) {
        super(1);
        this.P = i;
        this.Q = j;
        this.R = interfaceC2232Vl2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                InterfaceC2990b30.e0((InterfaceC2990b30) obj, this.Q, 0L, 0L, AbstractC9316yf3.h(((Number) this.R.getValue()).floatValue(), 0.0f, 1.0f), null, 118);
                return UG2.a;
            case 1:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                float fD = C2088Ub2.d(interfaceC2990b30.d());
                float fB = C2088Ub2.b(interfaceC2990b30.d());
                if (fD > 0.0f && fB > 0.0f) {
                    float fMin = Math.min(0.92f * fD, 0.95f * fB);
                    float f = (fD - fMin) / 2.0f;
                    float f2 = (fB - fMin) / 2.0f;
                    long j = this.Q;
                    ((LW1) interfaceC2990b30.H().P).M(f, f2);
                    try {
                        C1461Ob c1461ObA = AbstractC7148qa3.a();
                        float f3 = 0.5f * fMin;
                        float f4 = 0.86f * fMin;
                        c1461ObA.i(f3, f4);
                        float f5 = 0.46f * fMin;
                        float f6 = 0.02f * fMin;
                        c1461ObA.f((-fMin) * 0.16f, f5, fMin * 0.17f, f6, f3, fMin * 0.27f);
                        c1461ObA.f(fMin * 0.83f, f6, fMin * 1.16f, f5, f3, f4);
                        c1461ObA.e();
                        InterfaceC2990b30.k(interfaceC2990b30, c1461ObA, C0675Gm0.e0(new C5911ly1[]{new C5911ly1(Float.valueOf(0.0f), new C8427vM(C8427vM.b(0.24f, j))), new C5911ly1(Float.valueOf(1.0f), new C8427vM(C8427vM.b(0.07f, j)))}, fMin, 8), 0.0f, null, 60);
                        interfaceC2990b30.H().t().o();
                        interfaceC2990b30.H().t().d(c1461ObA, 1);
                        Iterator it = AbstractC5174jC1.a.iterator();
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            InterfaceC2232Vl2 interfaceC2232Vl2 = this.R;
                            if (zHasNext) {
                                List list = (List) it.next();
                                C1461Ob c1461ObA2 = AbstractC7148qa3.a();
                                int i = 0;
                                for (Object obj2 : list) {
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        AbstractC6820pM.q();
                                        throw null;
                                    }
                                    long j2 = ((C1935Sp1) obj2).a;
                                    if (i == 0) {
                                        c1461ObA2.i(C1935Sp1.e(j2) * fMin, C1935Sp1.f(j2) * fMin);
                                    } else {
                                        c1461ObA2.h(C1935Sp1.e(j2) * fMin, C1935Sp1.f(j2) * fMin);
                                    }
                                    i = i2;
                                }
                                InterfaceC2990b30.Q(interfaceC2990b30, c1461ObA2, C8427vM.b(((Number) ((C9184yA0) interfaceC2232Vl2).R.getValue()).floatValue() * 0.22f, j), new C8279un2(fMin * 0.045f, 0.0f, 0, 0, null, 30), 52);
                                InterfaceC2990b30.Q(interfaceC2990b30, c1461ObA2, C8427vM.b(((Number) interfaceC2232Vl2.getValue()).floatValue() * 0.7f, j), new C8279un2(fMin * 0.012f, 0.0f, 0, 0, null, 30), 52);
                            } else {
                                interfaceC2990b30.H().t().k();
                                InterfaceC2990b30.Q(interfaceC2990b30, c1461ObA, C8427vM.b(((Number) ((C9184yA0) interfaceC2232Vl2).R.getValue()).floatValue() * 0.35f, j), new C8279un2(fMin * 0.008f, 0.0f, 0, 0, null, 30), 52);
                                ((LW1) interfaceC2990b30.H().P).M(-f, -f2);
                            }
                        }
                    } catch (Throwable th) {
                        ((LW1) interfaceC2990b30.H().P).M(-f, -f2);
                        throw th;
                    }
                }
                return UG2.a;
            default:
                InterfaceC2990b30 interfaceC2990b31 = (InterfaceC2990b30) obj;
                float fD2 = C2088Ub2.d(interfaceC2990b31.d()) / 3;
                for (int i3 = 0; i3 < 3; i3++) {
                    float f7 = i3;
                    float fAbs = ((Math.abs((float) Math.sin(AbstractC6494o8.r(f7, 0.28f, ((Number) this.R.getValue()).floatValue(), 3.1415927f))) * 0.75f) + 0.25f) * C2088Ub2.b(interfaceC2990b31.d());
                    float f8 = (f7 + 0.5f) * fD2;
                    float f9 = fAbs / 2.0f;
                    interfaceC2990b31.y(this.Q, R73.a(f8, (C2088Ub2.b(interfaceC2990b31.d()) / 2.0f) - f9), R73.a(f8, (C2088Ub2.b(interfaceC2990b31.d()) / 2.0f) + f9), fD2 * 0.42f, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                }
                return UG2.a;
        }
    }
}
