package defpackage;

import androidx.compose.ui.input.key.a;

/* JADX INFO: renamed from: Xz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2496Xz2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ C3875eM0 P;
    public final /* synthetic */ C4901iA2 Q;
    public final /* synthetic */ C6775pA2 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC2247Vp1 U;
    public final /* synthetic */ PG2 V;
    public final /* synthetic */ InterfaceC0139Bi0 W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2496Xz2(C3875eM0 c3875eM0, C4901iA2 c4901iA2, C6775pA2 c6775pA2, boolean z, boolean z2, InterfaceC2247Vp1 interfaceC2247Vp1, PG2 pg2, C9263yU c9263yU, int i) {
        super(3);
        this.P = c3875eM0;
        this.Q = c4901iA2;
        this.R = c6775pA2;
        this.S = z;
        this.T = z2;
        this.U = interfaceC2247Vp1;
        this.V = pg2;
        this.W = c9263yU;
        this.X = i;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        ((Number) obj3).intValue();
        c7639sQ.b0(851809892);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = new RA2();
            c7639sQ.l0(objQ);
        }
        RA2 ra2 = (RA2) objQ;
        Object objQ2 = c7639sQ.Q();
        if (objQ2 == c6536oI) {
            objQ2 = new UW();
            c7639sQ.l0(objQ2);
        }
        PG2 pg2 = this.V;
        C9263yU c9263yU = (C9263yU) this.W;
        C2392Wz2 c2392Wz2 = new C2392Wz2(this.P, this.Q, this.R, this.S, this.T, ra2, this.U, pg2, (UW) objQ2, c9263yU, this.X);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        boolean zI = c7639sQ.i(c2392Wz2);
        Object objQ3 = c7639sQ.Q();
        if (zI || objQ3 == c6536oI) {
            objQ3 = new C3663da(1, c2392Wz2, C2392Wz2.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, 18);
            c7639sQ.l0(objQ3);
        }
        InterfaceC3170bi1 interfaceC3170bi1A = a.a(c2527Yh1, (InterfaceC0139Bi0) ((AbstractC1386Ni0) objQ3));
        c7639sQ.r(false);
        return interfaceC3170bi1A;
    }
}
