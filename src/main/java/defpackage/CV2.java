package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class CV2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C5766lQ1 U;
    public final /* synthetic */ HO1 V;
    public final /* synthetic */ InterfaceC6289nN0 W;
    public final /* synthetic */ DV2 X;
    public final /* synthetic */ View Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CV2(C5766lQ1 c5766lQ1, HO1 ho1, InterfaceC6289nN0 interfaceC6289nN0, DV2 dv2, View view, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c5766lQ1;
        this.V = ho1;
        this.W = interfaceC6289nN0;
        this.X = dv2;
        this.Y = view;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((CV2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        CV2 cv2 = new CV2(this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
        cv2.T = obj;
        return cv2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a0  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        SD0 sd0;
        C2020Tk2 c2020Tk2F;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        DV2 dv2 = this.X;
        InterfaceC6289nN0 interfaceC6289nN0 = this.W;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sd0 = (SD0) this.T;
            try {
                Gg3.i(obj);
                if (sd0 != null) {
                    sd0.g(null);
                }
                interfaceC6289nN0.f().f(dv2);
                return ug2;
            } catch (Throwable th) {
                th = th;
                if (sd0 != null) {
                    sd0.g(null);
                }
                interfaceC6289nN0.f().f(dv2);
                throw th;
            }
        }
        Gg3.i(obj);
        WU wu = (WU) this.T;
        try {
            C7989ti1 c7989ti1 = (C7989ti1) this.U.O;
            if (c7989ti1 != null) {
                InterfaceC2336Wl2 interfaceC2336Wl2A = FV2.a(this.Y.getContext().getApplicationContext());
                c7989ti1.O.i(((Number) interfaceC2336Wl2A.getValue()).floatValue());
                c2020Tk2F = AbstractC5030if3.f(wu, null, 0, new BV2(interfaceC2336Wl2A, c7989ti1, null), 3);
            } else {
                c2020Tk2F = null;
            }
            try {
                HO1 ho1 = this.V;
                this.T = c2020Tk2F;
                this.S = 1;
                ho1.getClass();
                Object objH = AbstractC5030if3.h(ho1.a, new FO1(ho1, new GO1(ho1, null), X53.a(this.P), null), this);
                if (objH != xu) {
                    objH = ug2;
                }
                if (objH != xu) {
                    objH = ug2;
                }
                if (objH == xu) {
                    return xu;
                }
                sd0 = c2020Tk2F;
                if (sd0 != null) {
                    sd0.g(null);
                }
                interfaceC6289nN0.f().f(dv2);
                return ug2;
            } catch (Throwable th2) {
                sd0 = c2020Tk2F;
                th = th2;
                if (sd0 != null) {
                    sd0.g(null);
                }
                interfaceC6289nN0.f().f(dv2);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            sd0 = null;
        }
    }
}
