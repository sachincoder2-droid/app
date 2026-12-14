package defpackage;

import com.getmaya.android.R;

/* JADX INFO: renamed from: uT0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8188uT0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ WU S;
    public final /* synthetic */ InterfaceC6123mk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8188uT0(boolean z, String str, boolean z2, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1) {
        super(3);
        this.P = z;
        this.Q = str;
        this.R = z2;
        this.S = c3639dU;
        this.T = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        InterfaceC3385cX1 interfaceC3385cX1 = (InterfaceC3385cX1) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ.g(interfaceC3385cX1) ? 4 : 2;
        }
        if ((iIntValue & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C6986pz0 c6986pz0F0 = AbstractC6726p03.f0();
            String strI = AbstractC5952m63.i(R.string.toolsui_ludo_roll, c7639sQ);
            C3639dU c3639dU = (C3639dU) this.S;
            int i = iIntValue & 14;
            int i2 = i | 196608;
            AbstractC7956tb3.b(interfaceC3385cX1, c6986pz0F0, strI, new JB(c3639dU, 11), this.P, AbstractC4532go0.u, c7639sQ, i2, 0);
            AbstractC7956tb3.b(interfaceC3385cX1, AbstractC3409cc3.c(), AbstractC5952m63.j(R.string.toolsui_ludo_maya_move, new Object[]{this.Q}, c7639sQ), new JB(c3639dU, 12), this.R, AbstractC4532go0.v, c7639sQ, i2, 0);
            C6986pz0 c6986pz0V = AbstractC6726p03.v();
            String strI2 = AbstractC5952m63.i(R.string.toolsui_ludo_quit, c7639sQ);
            c7639sQ.b0(2017083429);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = new YS0(this.T, 4);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC7956tb3.b(interfaceC3385cX1, c6986pz0V, strI2, (InterfaceC0035Ai0) objQ, false, AbstractC4532go0.w, c7639sQ, i | 199680, 8);
        }
        return UG2.a;
    }
}
