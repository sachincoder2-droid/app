package defpackage;

import androidx.compose.ui.layout.a;

/* JADX INFO: renamed from: gx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4570gx2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ ZA2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4570gx2(ZA2 za2, int i) {
        super(3);
        this.P = i;
        this.Q = za2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC8051tx2.k(AbstractC8051tx2.a, this.Q, true, c7639sQ, 392);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                c7639sQ2.b0(1582736677);
                GY gy = (GY) c7639sQ2.l(CQ.f);
                InterfaceC7175qg0 interfaceC7175qg0 = (InterfaceC7175qg0) c7639sQ2.l(CQ.i);
                EnumC8144uI0 enumC8144uI0 = (EnumC8144uI0) c7639sQ2.l(CQ.l);
                ZA2 za2 = this.Q;
                boolean zG = c7639sQ2.g(za2) | c7639sQ2.g(enumC8144uI0);
                Object objQ = c7639sQ2.Q();
                C6536oI c6536oI = C6300nQ.a;
                if (zG || objQ == c6536oI) {
                    objQ = Va3.e(za2, enumC8144uI0);
                    c7639sQ2.l0(objQ);
                }
                ZA2 za3 = (ZA2) objQ;
                boolean zG2 = c7639sQ2.g(interfaceC7175qg0) | c7639sQ2.g(za3);
                Object objQ2 = c7639sQ2.Q();
                if (zG2 || objQ2 == c6536oI) {
                    C7192qj2 c7192qj2 = za3.a;
                    AbstractC7442rg0 abstractC7442rg0 = c7192qj2.f;
                    C1794Rg0 c1794Rg0 = c7192qj2.c;
                    if (c1794Rg0 == null) {
                        c1794Rg0 = C1794Rg0.S;
                    }
                    C1378Ng0 c1378Ng0 = c7192qj2.d;
                    int i = c1378Ng0 != null ? c1378Ng0.a : 0;
                    C1482Og0 c1482Og0 = c7192qj2.e;
                    objQ2 = ((C7710sg0) interfaceC7175qg0).b(abstractC7442rg0, c1794Rg0, i, c1482Og0 != null ? c1482Og0.a : 1);
                    c7639sQ2.l0(objQ2);
                }
                InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) objQ2;
                Object objQ3 = c7639sQ2.Q();
                Object obj4 = objQ3;
                if (objQ3 == c6536oI) {
                    Object value = interfaceC2232Vl2.getValue();
                    C6239nA2 c6239nA2 = new C6239nA2();
                    c6239nA2.a = enumC8144uI0;
                    c6239nA2.b = gy;
                    c6239nA2.c = interfaceC7175qg0;
                    c6239nA2.d = za2;
                    c6239nA2.e = value;
                    c6239nA2.f = AbstractC1456Nz2.a(za2, gy, interfaceC7175qg0, AbstractC1456Nz2.a, 1);
                    c7639sQ2.l0(c6239nA2);
                    obj4 = c6239nA2;
                }
                C6239nA2 c6239nA3 = (C6239nA2) obj4;
                Object value2 = interfaceC2232Vl2.getValue();
                if (enumC8144uI0 != c6239nA3.a || !AbstractC2894ag3.b(gy, c6239nA3.b) || !AbstractC2894ag3.b(interfaceC7175qg0, c6239nA3.c) || !AbstractC2894ag3.b(za3, c6239nA3.d) || !AbstractC2894ag3.b(value2, c6239nA3.e)) {
                    c6239nA3.a = enumC8144uI0;
                    c6239nA3.b = gy;
                    c6239nA3.c = interfaceC7175qg0;
                    c6239nA3.d = za3;
                    c6239nA3.e = value2;
                    c6239nA3.f = AbstractC1456Nz2.a(za3, gy, interfaceC7175qg0, AbstractC1456Nz2.a, 1);
                }
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                boolean zI = c7639sQ2.i(c6239nA3);
                Object objQ4 = c7639sQ2.Q();
                if (zI || objQ4 == c6536oI) {
                    objQ4 = new C3410cd(c6239nA3, 29);
                    c7639sQ2.l0(objQ4);
                }
                InterfaceC3170bi1 interfaceC3170bi1B = a.b(c2527Yh1, (InterfaceC0659Gi0) objQ4);
                c7639sQ2.r(false);
                return interfaceC3170bi1B;
        }
    }
}
