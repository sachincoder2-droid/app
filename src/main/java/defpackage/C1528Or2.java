package defpackage;

import androidx.compose.foundation.layout.d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Or2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1528Or2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0555Fi0 Q;
    public final /* synthetic */ InterfaceC0555Fi0 R;
    public final /* synthetic */ InterfaceC0659Gi0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1528Or2(JN jn, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0659Gi0 interfaceC0659Gi0, int i) {
        super(2);
        this.P = i;
        this.Q = jn;
        this.R = interfaceC0555Fi0;
        this.S = interfaceC0659Gi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                InterfaceC4802ho2 interfaceC4802ho2 = (InterfaceC4802ho2) obj;
                long j = ((C5772lS) obj2).a;
                int i = C5772lS.i(j);
                List listF0 = interfaceC4802ho2.f0(EnumC1736Qr2.O, this.Q);
                int size = listF0.size();
                C5230jQ1 c5230jQ1 = new C5230jQ1();
                if (size > 0) {
                    c5230jQ1.O = i / size;
                }
                Integer numValueOf = 0;
                int size2 = listF0.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    numValueOf = Integer.valueOf(Math.max(((InterfaceC2299Wc1) listF0.get(i2)).e(c5230jQ1.O), numValueOf.intValue()));
                }
                int iIntValue = numValueOf.intValue();
                ArrayList arrayList = new ArrayList(listF0.size());
                int size3 = listF0.size();
                int i3 = 0;
                while (i3 < size3) {
                    InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) listF0.get(i3);
                    int i4 = c5230jQ1.O;
                    arrayList.add(interfaceC2299Wc1.b(C5772lS.a(i4, i4, iIntValue, iIntValue)));
                    i3++;
                    i = i;
                }
                int i5 = i;
                ArrayList arrayList2 = new ArrayList(size);
                for (int i6 = 0; i6 < size; i6++) {
                    K10 k10 = new K10(interfaceC4802ho2.z0(Math.min(((InterfaceC2299Wc1) listF0.get(i6)).Z(iIntValue), c5230jQ1.O)) - (AbstractC0385Dr2.c * 2));
                    K10 k11 = new K10(24);
                    if (k10.compareTo(k11) < 0) {
                        k10 = k11;
                    }
                    arrayList2.add(new C0489Er2(interfaceC4802ho2.z0(c5230jQ1.O) * i6, interfaceC4802ho2.z0(c5230jQ1.O), k10.O));
                }
                return interfaceC4802ho2.q(i5, iIntValue, R50.O, new C1424Nr2(arrayList, interfaceC4802ho2, this.R, c5230jQ1, j, iIntValue, this.S, arrayList2, i5));
            default:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(C2527Yh1.b, 1.0f);
                    InterfaceC0555Fi0 interfaceC0555Fi0 = this.Q;
                    boolean zG = c7639sQ.g(interfaceC0555Fi0);
                    InterfaceC0555Fi0 interfaceC0555Fi1 = this.R;
                    boolean zG2 = zG | c7639sQ.g(interfaceC0555Fi1);
                    InterfaceC0659Gi0 interfaceC0659Gi0 = this.S;
                    boolean zG3 = zG2 | c7639sQ.g(interfaceC0659Gi0);
                    Object objQ = c7639sQ.Q();
                    if (zG3 || objQ == C6300nQ.a) {
                        objQ = new C1528Or2((JN) interfaceC0555Fi0, interfaceC0555Fi1, interfaceC0659Gi0, 0);
                        c7639sQ.l0(objQ);
                    }
                    AbstractC3548d73.a(interfaceC3170bi1D, (InterfaceC0555Fi0) objQ, c7639sQ, 6, 0);
                }
                return UG2.a;
        }
    }
}
