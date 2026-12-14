package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: n71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6223n71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ MayaForegroundService U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6223n71(boolean z, MayaForegroundService mayaForegroundService, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = z;
        this.U = mayaForegroundService;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6223n71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6223n71(this.T, this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003e A[Catch: all -> 0x0012, TryCatch #0 {all -> 0x0012, blocks: (B:6:0x000e, B:26:0x005d, B:12:0x001c, B:20:0x0036, B:22:0x003e, B:15:0x0023, B:17:0x0027, B:23:0x0046), top: B:31:0x0008 }] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                if (this.T) {
                    MayaForegroundService mayaForegroundService = this.U;
                    this.S = 1;
                    GD0 gd0 = MayaForegroundService.T5;
                    obj = mayaForegroundService.D1("go_to_sleep", this);
                    if (obj == xu) {
                        return xu;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        MayaForegroundService mayaForegroundService2 = this.U;
                        GD0 gd1 = MayaForegroundService.T5;
                        mayaForegroundService2.g2();
                    }
                } else {
                    MayaForegroundService mayaForegroundService3 = this.U;
                    EnumC0914Iu enumC0914Iu = EnumC0914Iu.P;
                    int i2 = this.V;
                    this.S = 2;
                    GD0 gd2 = MayaForegroundService.T5;
                    if (mayaForegroundService3.C1(enumC0914Iu, i2, 15000L, "go_to_sleep", this) == xu) {
                        return xu;
                    }
                    MayaForegroundService mayaForegroundService4 = this.U;
                    GD0 gd3 = MayaForegroundService.T5;
                    mayaForegroundService4.g2();
                }
            } else if (i == 1) {
                Gg3.i(obj);
                if (((Boolean) obj).booleanValue()) {
                    MayaForegroundService mayaForegroundService5 = this.U;
                    GD0 gd4 = MayaForegroundService.T5;
                    mayaForegroundService5.g2();
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
                MayaForegroundService mayaForegroundService6 = this.U;
                GD0 gd5 = MayaForegroundService.T5;
                mayaForegroundService6.g2();
            }
            this.U.p4 = 0L;
            return UG2.a;
        } catch (Throwable th) {
            this.U.p4 = 0L;
            throw th;
        }
    }
}
