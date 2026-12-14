package defpackage;

import android.content.pm.PackageInfo;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class S41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S41(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((S41) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        S41 s41 = new S41(this.U, interfaceC4174fU);
        s41.T = obj;
        return s41;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0095 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        S72 s72D;
        long j;
        long j2;
        XU xu = XU.O;
        Object obj2 = this.S;
        MayaForegroundService mayaForegroundService = this.U;
        try {
            try {
                try {
                    if (obj2 != 0) {
                        if (obj2 == 1) {
                            WU wu = (WU) this.T;
                            Gg3.i(obj);
                            obj2 = wu;
                        } else if (obj2 == 2) {
                            Gg3.i(obj);
                            PackageInfo packageInfo = mayaForegroundService.getPackageManager().getPackageInfo(mayaForegroundService.getPackageName(), 0);
                            s72D = S72.g.d(mayaForegroundService.getApplicationContext());
                            j = packageInfo.firstInstallTime;
                            j2 = packageInfo.lastUpdateTime;
                            this.T = null;
                            this.S = 3;
                            if (s72D.a(j, j2, this) == xu) {
                                return xu;
                            }
                        } else {
                            if (obj2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Gg3.i(obj);
                        }
                        return UG2.a;
                    }
                    Gg3.i(obj);
                    WU wu2 = (WU) this.T;
                    try {
                        AbstractC7981tg3.n(mayaForegroundService.getApplicationContext());
                    } catch (Throwable unused) {
                    }
                    try {
                        AbstractC8909x83.f(mayaForegroundService.getApplicationContext());
                    } catch (Throwable unused2) {
                    }
                    S72 s72D2 = S72.g.d(mayaForegroundService.getApplicationContext());
                    this.T = wu2;
                    this.S = 1;
                    obj2 = wu2;
                    if (s72D2.x(this) == xu) {
                        return xu;
                    }
                } catch (Throwable unused3) {
                }
            } catch (Throwable unused4) {
            }
            S72 s72D3 = S72.g.d(mayaForegroundService.getApplicationContext());
            this.T = obj2;
            this.S = 2;
            if (s72D3.y(this) == xu) {
                return xu;
            }
            PackageInfo packageInfo2 = mayaForegroundService.getPackageManager().getPackageInfo(mayaForegroundService.getPackageName(), 0);
            s72D = S72.g.d(mayaForegroundService.getApplicationContext());
            j = packageInfo2.firstInstallTime;
            j2 = packageInfo2.lastUpdateTime;
            this.T = null;
            this.S = 3;
            if (s72D.a(j, j2, this) == xu) {
                return xu;
            }
        } catch (Throwable unused5) {
        }
        return UG2.a;
    }
}
