package defpackage;

import android.os.PowerManager;
import android.os.SystemClock;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.Set;

/* JADX INFO: renamed from: y81, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9175y81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public int T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9175y81(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9175y81) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9175y81(this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i;
        Object nu1;
        XU xu = XU.O;
        int i2 = this.T;
        if (i2 == 0) {
            Gg3.i(obj);
            i = 0;
        } else {
            if (i2 != 1 && i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.S;
            Gg3.i(obj);
        }
        while (true) {
            if (!this.U.e0 && !this.U.C0) {
                break;
            }
            MayaForegroundService mayaForegroundService = this.U;
            if (mayaForegroundService.h0 != null) {
                break;
            }
            int i3 = i + 1;
            try {
                mayaForegroundService.h0 = C7374rQ2.a.b(mayaForegroundService.getApplicationContext());
                MayaForegroundService mayaForegroundService2 = this.U;
                if (!mayaForegroundService2.m0) {
                    break;
                }
                mayaForegroundService2.m0 = false;
                mayaForegroundService2.Z3(MayaForegroundService.Y5);
                break;
            } catch (C2423Xh1 unused) {
                MayaForegroundService mayaForegroundService3 = this.U;
                if (mayaForegroundService3.e0 && mayaForegroundService3.P == null) {
                    int i4 = mayaForegroundService3.M5;
                    try {
                        nu1 = Boolean.valueOf(((PowerManager) mayaForegroundService3.getSystemService("power")).isPowerSaveMode());
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (nu1 instanceof NU1) {
                        nu1 = obj2;
                    }
                    boolean zBooleanValue = ((Boolean) nu1).booleanValue();
                    Set set = CQ2.a;
                    C2215Vh1 c2215Vh1 = C2215Vh1.a;
                    long j = C2215Vh1.e;
                    long jElapsedRealtime = 0;
                    if ((C2215Vh1.b == 1) && !C2215Vh1.d && j != 0) {
                        jElapsedRealtime = SystemClock.elapsedRealtime() - j;
                    }
                    Integer numValueOf = null;
                    if (jElapsedRealtime >= 60000) {
                        if (CQ2.a.contains(Integer.valueOf(i4)) || i4 == R.string.system_status_wake_waits || i4 == R.string.system_status_wake_waits_saver) {
                            int i5 = zBooleanValue ? R.string.system_status_wake_waits_saver : R.string.system_status_wake_waits;
                            if (i4 != i5) {
                                numValueOf = Integer.valueOf(i5);
                            }
                        }
                    }
                    if (numValueOf != null) {
                        int iIntValue = numValueOf.intValue();
                        if (i4 != R.string.system_status_wake_waits && i4 != R.string.system_status_wake_waits_saver) {
                            if (mayaForegroundService3.n0 == null) {
                                File file = AbstractC3806e6.a;
                                AbstractC0094Ax.v("WAKE standby line now says the wake word waits for a core (saver=", zBooleanValue ? "on" : "off", ")");
                            }
                            mayaForegroundService3.n0 = Integer.valueOf(i4);
                        }
                        mayaForegroundService3.Z3(iIntValue);
                    }
                }
                this.S = i;
                this.T = 1;
                if (R03.b(3000L, this) == xu) {
                    return xu;
                }
            } catch (Throwable unused2) {
                MayaForegroundService mayaForegroundService4 = this.U;
                if (!mayaForegroundService4.m0) {
                    mayaForegroundService4.m0 = true;
                    mayaForegroundService4.Z3(R.string.system_status_wake_loading);
                }
                long jF = AbstractC9316yf3.f(((long) i3) * 2000, 30000L);
                this.S = i3;
                this.T = 2;
                if (R03.b(jF, this) == xu) {
                    return xu;
                }
                i = i3;
            }
        }
        MayaForegroundService mayaForegroundService5 = this.U;
        C7642sQ2 c7642sQ2 = mayaForegroundService5.h0;
        if ((mayaForegroundService5.e0 || this.U.C0) && c7642sQ2 != null) {
            MayaForegroundService mayaForegroundService6 = this.U;
            if (mayaForegroundService6.g0 == null) {
                mayaForegroundService6.E3(c7642sQ2);
            }
        }
        return UG2.a;
    }
}
