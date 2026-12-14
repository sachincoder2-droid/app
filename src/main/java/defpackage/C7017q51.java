package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: q51, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7017q51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long S;
    public int T;
    public final /* synthetic */ C7409rZ1 U;
    public final /* synthetic */ MayaForegroundService V;
    public final /* synthetic */ long W;
    public final /* synthetic */ String X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7017q51(C7409rZ1 c7409rZ1, MayaForegroundService mayaForegroundService, long j, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c7409rZ1;
        this.V = mayaForegroundService;
        this.W = j;
        this.X = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7017q51) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7017q51(this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        long j;
        XU xu = XU.O;
        int i = this.T;
        if (i != 0) {
            if (i == 1) {
                j = this.S;
                Gg3.i(obj);
            } else {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return UG2.a;
        }
        Gg3.i(obj);
        j = this.U.j + 1800000;
        do {
            MayaForegroundService mayaForegroundService = this.V;
            GD0 gd0 = MayaForegroundService.T5;
            if ((!mayaForegroundService.n2() && !this.V.t0 && !this.V.r0) || System.currentTimeMillis() >= j) {
                if (this.V.n2() || this.V.t0 || this.V.r0) {
                    MayaForegroundService mayaForegroundService2 = this.V;
                    C7409rZ1 c7409rZ1 = this.U;
                    this.T = 2;
                    if (mayaForegroundService2.T1(c7409rZ1, "phone call", this) == xu) {
                        return xu;
                    }
                } else {
                    MayaForegroundService mayaForegroundService3 = this.V;
                    long j2 = this.W;
                    String str = this.X;
                    this.T = 3;
                    if (MayaForegroundService.h0(mayaForegroundService3, j2, str, this) == xu) {
                        return xu;
                    }
                }
                return UG2.a;
            }
            this.S = j;
            this.T = 1;
        } while (R03.b(15000L, this) != xu);
        return xu;
    }
}
