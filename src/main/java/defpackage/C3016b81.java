package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: b81, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3016b81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5766lQ1 T;
    public final /* synthetic */ Long U;
    public final /* synthetic */ MayaForegroundService V;
    public final /* synthetic */ C3937eb1 W;
    public final /* synthetic */ C4205fb1 X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ WM0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3016b81(C5766lQ1 c5766lQ1, Long l, MayaForegroundService mayaForegroundService, C3937eb1 c3937eb1, C4205fb1 c4205fb1, long j, WM0 wm0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5766lQ1;
        this.U = l;
        this.V = mayaForegroundService;
        this.W = c3937eb1;
        this.X = c4205fb1;
        this.Y = j;
        this.Z = wm0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3016b81) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3016b81(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3937eb1 c3937eb1;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            VX vx = (VX) this.T.O;
            this.S = 1;
            obj = vx.W(this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        WL0 wl0 = (WL0) obj;
        UG2 ug2 = UG2.a;
        Long l = this.U;
        MayaForegroundService mayaForegroundService = this.V;
        if (l != null && ((c3937eb1 = mayaForegroundService.P) == null || c3937eb1 != this.W)) {
            AbstractC3806e6.c("LEASE stamp ride answered after its session ended");
            return ug2;
        }
        C0432Ed1 c0432Ed1 = C8648wA0.a;
        C8648wA0.q();
        String str = this.X.h;
        C2020Tk2 c2020Tk2 = mayaForegroundService.l2;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        D71 d71 = new D71(wl0, this.Y, mayaForegroundService, str, null);
        C3639dU c3639dU = mayaForegroundService.O;
        mayaForegroundService.l2 = AbstractC5030if3.f(c3639dU, null, 0, d71, 3);
        WM0 wm0 = this.Z;
        if (!wm0.s()) {
            C2020Tk2 c2020Tk3 = mayaForegroundService.m2;
            if (c2020Tk3 != null) {
                c2020Tk3.g(null);
            }
            mayaForegroundService.m2 = AbstractC5030if3.f(c3639dU, null, 0, new C71(wm0, mayaForegroundService, null), 3);
        }
        return ug2;
    }
}
