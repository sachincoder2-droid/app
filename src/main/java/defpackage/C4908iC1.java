package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: iC1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4908iC1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ NY1 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ InterfaceC2232Vl2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4908iC1(boolean z, NY1 ny1, long j, C9184yA0 c9184yA0) {
        super(1);
        this.P = z;
        this.Q = ny1;
        this.R = j;
        this.S = c9184yA0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        float fFloatValue = ((Number) this.S.getValue()).floatValue() * (this.P ? 1.0f : 0.62f);
        NY1 ny1 = this.Q;
        ny1.getClass();
        float fD = C2088Ub2.d(interfaceC2990b30.d());
        float fB = C2088Ub2.b(interfaceC2990b30.d());
        float fMin = Math.min(fD, fB);
        Iterator it = ny1.b.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            long j = this.R;
            int i = 0;
            if (!zHasNext) {
                for (MY1 my1 : ny1.a) {
                    long jA = R73.a(C1935Sp1.e(my1.a) * fD, C1935Sp1.f(my1.a) * fB);
                    float f = my1.b * fMin;
                    interfaceC2990b30.G(C8427vM.b(0.095f * fFloatValue, j), f, (120 & 4) != 0 ? interfaceC2990b30.b0() : jA, 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(fMin * 0.0025f, 0.0f, 0, 0, null, 30), null, 3);
                    interfaceC2990b30.G(C8427vM.b(0.06f * fFloatValue, j), f * 0.82f, (120 & 4) != 0 ? interfaceC2990b30.b0() : jA, 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(fMin * 0.0018f, 0.0f, 0, 0, null, 30), null, 3);
                    int i2 = 0;
                    while (true) {
                        int i3 = my1.c;
                        if (i2 < i3) {
                            float f2 = ((i2 / i3) * 6.2831855f) + my1.d;
                            float f3 = 0.88f * f;
                            float f4 = 0.99f * f;
                            double d = f2;
                            interfaceC2990b30.y(C8427vM.b(0.115f * fFloatValue, j), R73.a((((float) Math.cos(d)) * f3) + C1935Sp1.e(jA), (((float) Math.sin(d)) * f3) + C1935Sp1.f(jA)), R73.a((((float) Math.cos(d)) * f4) + C1935Sp1.e(jA), (((float) Math.sin(d)) * f4) + C1935Sp1.f(jA)), fMin * 0.0022f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                            i2++;
                            j = j;
                            fFloatValue = fFloatValue;
                            fD = fD;
                            my1 = my1;
                        }
                    }
                }
                return UG2.a;
            }
            List list = (List) it.next();
            C1461Ob c1461ObA = AbstractC7148qa3.a();
            for (Object obj2 : list) {
                int i4 = i + 1;
                if (i < 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                long j2 = ((C1935Sp1) obj2).a;
                float fE = C1935Sp1.e(j2) * fD;
                float f5 = C1935Sp1.f(j2) * fB;
                if (i == 0) {
                    c1461ObA.i(fE, f5);
                } else {
                    c1461ObA.h(fE, f5);
                }
                i = i4;
            }
            InterfaceC2990b30.Q(interfaceC2990b30, c1461ObA, C8427vM.b(0.085f * fFloatValue, j), new C8279un2(fMin * 0.012f, 0.0f, 0, 0, null, 30), 52);
            InterfaceC2990b30.Q(interfaceC2990b30, c1461ObA, C8427vM.b(0.17f * fFloatValue, j), new C8279un2(fMin * 0.0035f, 0.0f, 0, 0, null, 30), 52);
        }
    }
}
