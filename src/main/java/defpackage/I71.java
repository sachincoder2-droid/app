package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class I71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ C4696hQ1 U;
    public final /* synthetic */ C4696hQ1 V;
    public final /* synthetic */ C4696hQ1 W;
    public final /* synthetic */ C5766lQ1 X;
    public final /* synthetic */ C5766lQ1 Y;
    public final /* synthetic */ C5766lQ1 Z;
    public final /* synthetic */ C5230jQ1 a0;
    public final /* synthetic */ C5230jQ1 b0;
    public final /* synthetic */ C4696hQ1 c0;
    public final /* synthetic */ C5766lQ1 d0;
    public final /* synthetic */ C5766lQ1 e0;
    public final /* synthetic */ C5766lQ1 f0;
    public final /* synthetic */ D91 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I71(MayaForegroundService mayaForegroundService, C4696hQ1 c4696hQ1, C4696hQ1 c4696hQ2, C4696hQ1 c4696hQ3, C5766lQ1 c5766lQ1, C5766lQ1 c5766lQ2, C5766lQ1 c5766lQ3, C5230jQ1 c5230jQ1, C5230jQ1 c5230jQ2, C4696hQ1 c4696hQ4, C5766lQ1 c5766lQ4, C5766lQ1 c5766lQ5, C5766lQ1 c5766lQ6, D91 d91, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = c4696hQ1;
        this.V = c4696hQ2;
        this.W = c4696hQ3;
        this.X = c5766lQ1;
        this.Y = c5766lQ2;
        this.Z = c5766lQ3;
        this.a0 = c5230jQ1;
        this.b0 = c5230jQ2;
        this.c0 = c4696hQ4;
        this.d0 = c5766lQ4;
        this.e0 = c5766lQ5;
        this.f0 = c5766lQ6;
        this.g0 = d91;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((I71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new I71(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        MayaForegroundService mayaForegroundService = this.T;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        try {
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                    return ug2;
                }
                Gg3.i(obj);
                C2514Ye0 c2514Ye0 = new C2514Ye0(S72.g.d(mayaForegroundService.getApplicationContext()).f, mayaForegroundService.e2, new C8199uW(3, null));
                ZN1 zn1 = WM0.w.v(mayaForegroundService.getApplicationContext()).p;
                TM0 tm0 = new TM0(3, 1, null);
                try {
                    H71 h71 = new H71(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.T, this.c0, this.d0, this.e0, this.f0, this.g0);
                    this.S = 1;
                    Object objA = Sh3.a(this, h71, C2618Ze0.Q, new C1682Qe0(tm0, null, 1), new InterfaceC9308ye0[]{c2514Ye0, zn1});
                    if (objA != xu) {
                        objA = ug2;
                    }
                    return objA == xu ? xu : ug2;
                } catch (Exception unused) {
                    return ug2;
                }
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Exception unused2) {
        }
    }
}
