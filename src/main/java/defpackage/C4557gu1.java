package defpackage;

import androidx.compose.foundation.layout.d;
import java.util.List;

/* JADX INFO: renamed from: gu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4557gu1 extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4557gu1(int i, List list) {
        super(4);
        this.P = i;
        this.Q = list;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        switch (this.P) {
            case 0:
                GJ0 gj0 = (GJ0) obj;
                int iIntValue = ((Number) obj2).intValue();
                C7639sQ c7639sQ = (C7639sQ) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i = (c7639sQ.g(gj0) ? 4 : 2) | iIntValue2;
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= c7639sQ.e(iIntValue) ? 32 : 16;
                }
                if ((i & 147) == 146 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    String str = (String) this.Q.get(iIntValue);
                    c7639sQ.b0(-1094864168);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(str, d.d(C2527Yh1.b, 1.0f), C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 48, 0, 65528);
                    c7639sQ.r(false);
                }
                break;
            case 1:
                C6005mJ0 c6005mJ0 = (C6005mJ0) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                C7639sQ c7639sQ2 = (C7639sQ) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i2 = (c7639sQ2.g(c6005mJ0) ? 4 : 2) | iIntValue4;
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= c7639sQ2.e(iIntValue3) ? 32 : 16;
                }
                if ((i2 & 147) == 146 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    long jLongValue = ((Number) this.Q.get(iIntValue3)).longValue();
                    c7639sQ2.b0(-2088678300);
                    AbstractC6885pb3.h(jLongValue, c7639sQ2, 0);
                    c7639sQ2.r(false);
                }
                break;
            default:
                GJ0 gj1 = (GJ0) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                C7639sQ c7639sQ3 = (C7639sQ) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 6) == 0) {
                    i3 = (c7639sQ3.g(gj1) ? 4 : 2) | iIntValue6;
                } else {
                    i3 = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i3 |= c7639sQ3.e(iIntValue5) ? 32 : 16;
                }
                if ((i3 & 147) == 146 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    E00 e00 = (E00) this.Q.get(iIntValue5);
                    c7639sQ3.b0(-1499255457);
                    AbstractC7420rb3.a(e00.c, AbstractC6622oc3.f(e00.d, c7639sQ3), e00.b, null, c7639sQ3, 0);
                    c7639sQ3.r(false);
                }
                break;
        }
        return UG2.a;
    }
}
