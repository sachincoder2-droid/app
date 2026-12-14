package defpackage;

import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class ZS0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ C6045mT0 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ FW1 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ WU T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZS0(C6045mT0 c6045mT0, boolean z, FW1 fw1, boolean z2, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(3);
        this.P = c6045mT0;
        this.Q = z;
        this.R = fw1;
        this.S = z2;
        this.T = c3639dU;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        InterfaceC3385cX1 interfaceC3385cX1 = (InterfaceC3385cX1) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ.g(interfaceC3385cX1) ? 4 : 2;
        }
        int i = iIntValue;
        if ((i & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(1468946252);
            C6045mT0 c6045mT0 = this.P;
            boolean zC = c6045mT0.c();
            C6536oI c6536oI = C6300nQ.a;
            if (zC && !c6045mT0.b()) {
                C6986pz0 c6986pz0F0 = AbstractC6726p03.f0();
                String strI = AbstractC5952m63.i(R.string.toolsui_ludo_roll, c7639sQ);
                C3639dU c3639dU = (C3639dU) this.T;
                int i2 = i & 14;
                int i3 = i2 | 196608;
                AbstractC7956tb3.b(interfaceC3385cX1, c6986pz0F0, strI, new JB(c3639dU, 7), this.Q, AbstractC4532go0.u, c7639sQ, i3, 0);
                c7639sQ.b0(1468956257);
                FW1 fw1 = this.R;
                if (!(fw1 != null && fw1.c())) {
                    AbstractC7956tb3.b(interfaceC3385cX1, AbstractC3409cc3.c(), AbstractC5952m63.i(R.string.toolsui_proom_act_maya, c7639sQ), new JB(c3639dU, 8), (!c6045mT0.j || c6045mT0.r || this.S) ? false : true, AbstractC4532go0.v, c7639sQ, i3, 0);
                }
                c7639sQ.r(false);
                C6986pz0 c6986pz0R = AbstractC6726p03.r();
                String strI2 = AbstractC5952m63.i(R.string.toolsui_proom_act_resign, c7639sQ);
                c7639sQ.b0(1468968688);
                Object objQ = c7639sQ.Q();
                if (objQ == c6536oI) {
                    objQ = new YS0(this.U, 0);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                AbstractC7956tb3.b(interfaceC3385cX1, c6986pz0R, strI2, (InterfaceC0035Ai0) objQ, false, AbstractC4532go0.w, c7639sQ, i2 | 199680, 8);
            }
            c7639sQ.r(false);
            C6986pz0 c6986pz0M = AbstractC6726p03.m();
            String strI3 = AbstractC5952m63.i(R.string.toolsui_proom_act_chat, c7639sQ);
            c7639sQ.b0(1468973483);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = new YS0(this.V, 1);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            AbstractC7956tb3.b(interfaceC3385cX1, c6986pz0M, strI3, (InterfaceC0035Ai0) objQ2, false, null, c7639sQ, (i & 14) | 3072, 24);
        }
        return UG2.a;
    }
}
