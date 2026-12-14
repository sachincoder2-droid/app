package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import java.util.List;

/* JADX INFO: renamed from: zL0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9496zL0 extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9496zL0(List list, Object obj, long j, int i) {
        super(4);
        this.P = i;
        this.Q = list;
        this.S = obj;
        this.R = j;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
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
                    C5911ly1 c5911ly1 = (C5911ly1) this.Q.get(iIntValue);
                    c7639sQ.b0(-1405905898);
                    JK0 jk0 = (JK0) c5911ly1.O;
                    AbstractC4743hb3.b(d.d(C2527Yh1.b, 1.0f), new C1458Oa0(15, jk0, (InterfaceC6123mk1) this.S), null, 0L, null, 0.0f, null, ZF2.m(-1676289906, c7639sQ, new C9228yL0(jk0, this.R, (MK0) c5911ly1.P, 0)), c7639sQ, 12582918, 124);
                    c7639sQ.r(false);
                }
                break;
            default:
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
                    MK2 mk2 = (MK2) this.Q.get(iIntValue3);
                    c7639sQ2.b0(1039781136);
                    InterfaceC3170bi1 interfaceC3170bi1F = d.f(d.d(C2527Yh1.b, 1.0f), 116);
                    c7639sQ2.b0(172092765);
                    InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.S;
                    boolean zG = c7639sQ2.g(interfaceC0139Bi0) | c7639sQ2.g(mk2);
                    Object objQ = c7639sQ2.Q();
                    if (zG || objQ == C6300nQ.a) {
                        objQ = new C7038q92(21, (C6742p4) interfaceC0139Bi0, mk2);
                        c7639sQ2.l0(objQ);
                    }
                    c7639sQ2.r(false);
                    float f = 14;
                    AbstractC4743hb3.a(a.e(interfaceC3170bi1F, false, null, null, (InterfaceC0035Ai0) objQ, 7), this.R, 20, new C2175Ux1(f, f, f, f), ZF2.m(-1481902572, c7639sQ2, new C4129fI2(mk2, 2)), c7639sQ2, 28032, 0);
                    c7639sQ2.r(false);
                }
                break;
        }
        return UG2.a;
    }
}
