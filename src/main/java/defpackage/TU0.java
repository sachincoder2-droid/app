package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class TU0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ List P;
    public final /* synthetic */ Double Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ Integer T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TU0(List list, Double d, long j, long j2, Integer num, long j3) {
        super(1);
        this.P = list;
        this.Q = d;
        this.R = j;
        this.S = j2;
        this.T = num;
        this.U = j3;
    }

    public static final float c(float f, double d, double d2, float f2, double d3) {
        return f + ((float) (((d - d3) / d2) * ((double) f2)));
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        float f;
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        List list = this.P;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(((C2597Yz) it.next()).e));
        }
        double dA0 = AbstractC6552oM.a0(arrayList);
        Double d = this.Q;
        double dMin = Math.min(dA0, d != null ? d.doubleValue() : AbstractC6552oM.a0(arrayList));
        double dMax = Math.max(AbstractC6552oM.V(arrayList), d != null ? d.doubleValue() : AbstractC6552oM.V(arrayList));
        double d2 = dMax - dMin;
        Double dValueOf = Double.valueOf(d2);
        if (d2 <= 0.0d) {
            dValueOf = null;
        }
        double dDoubleValue = dValueOf != null ? dValueOf.doubleValue() : 1.0d;
        float fB = C2088Ub2.b(interfaceC2990b30.d()) * 0.08f;
        float f2 = 2;
        float fB2 = C2088Ub2.b(interfaceC2990b30.d()) - (fB * f2);
        float fD = C2088Ub2.d(interfaceC2990b30.d()) / (arrayList.size() - 1);
        int i = 0;
        while (i < 3) {
            int i2 = i + 1;
            float f3 = ((i2 * fB2) / 4.0f) + fB;
            interfaceC2990b30.y(this.U, R73.a(0.0f, f3), R73.a(C2088Ub2.d(interfaceC2990b30.d()), f3), 1.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
            i = i2;
            f2 = f2;
            d = d;
        }
        float f4 = f2;
        Double d3 = d;
        if (d3 != null) {
            f = 0.0f;
            interfaceC2990b30.y(this.R, R73.a(0.0f, c(fB, dMax, dDoubleValue, fB2, d3.doubleValue())), R73.a(C2088Ub2.d(interfaceC2990b30.d()), c(fB, dMax, dDoubleValue, fB2, d3.doubleValue())), interfaceC2990b30.C(1), (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : Ki3.q(new float[]{8.0f, 8.0f}), 1.0f, null, 3);
        } else {
            f = 0.0f;
        }
        C1461Ob c1461ObA = AbstractC7148qa3.a();
        c1461ObA.i(f, c(fB, dMax, dDoubleValue, fB2, ((Number) AbstractC6552oM.I(arrayList)).doubleValue()));
        int i3 = 0;
        for (Object obj2 : arrayList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            double dDoubleValue2 = ((Number) obj2).doubleValue();
            if (i3 > 0) {
                c1461ObA.h(i3 * fD, c(fB, dMax, dDoubleValue, fB2, dDoubleValue2));
            }
            i3 = i4;
        }
        C1461Ob c1461ObA2 = AbstractC7148qa3.a();
        InterfaceC0620Fy1.d(c1461ObA2, c1461ObA);
        c1461ObA2.h(C2088Ub2.d(interfaceC2990b30.d()), C2088Ub2.b(interfaceC2990b30.d()));
        c1461ObA2.h(f, C2088Ub2.b(interfaceC2990b30.d()));
        c1461ObA2.e();
        long j = this.S;
        InterfaceC2990b30.k(interfaceC2990b30, c1461ObA2, C0675Gm0.d0(AbstractC6820pM.i(new C8427vM(C8427vM.b(0.22f, j)), new C8427vM(C8427vM.b(f, j))), f, f, 14), 0.0f, null, 60);
        InterfaceC2990b30.Q(interfaceC2990b30, c1461ObA, this.S, new C8279un2(interfaceC2990b30.C(f4), 0.0f, 1, 0, null, 26), 52);
        Integer num = this.T;
        Integer numValueOf = num != null ? Integer.valueOf(AbstractC9316yf3.i(num.intValue(), 0, AbstractC6820pM.f(arrayList))) : null;
        if (numValueOf != null) {
            float fIntValue = numValueOf.intValue() * fD;
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            interfaceC2990b30.y(C4506gi.c().q, R73.a(fIntValue, f), R73.a(fIntValue, C2088Ub2.b(interfaceC2990b30.d())), interfaceC2990b30.C(1), (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
            c4506gi.a();
            interfaceC2990b30.G(C4506gi.c().h, interfaceC2990b30.C(5), (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(fIntValue, c(fB, dMax, dDoubleValue, fB2, ((Number) arrayList.get(numValueOf.intValue())).doubleValue())), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
            interfaceC2990b30.G(this.S, interfaceC2990b30.C((float) 3.5d), (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(fIntValue, c(fB, dMax, dDoubleValue, fB2, ((Number) arrayList.get(numValueOf.intValue())).doubleValue())), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
        } else {
            interfaceC2990b30.G(this.S, interfaceC2990b30.C(3), (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(C2088Ub2.d(interfaceC2990b30.d()), c(fB, dMax, dDoubleValue, fB2, ((Number) AbstractC6552oM.R(arrayList)).doubleValue())), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
        }
        return UG2.a;
    }
}
