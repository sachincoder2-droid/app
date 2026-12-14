package defpackage;

import android.os.SystemClock;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: renamed from: b91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3021b91 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public NR1 S;
    public long T;
    public int U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ MayaForegroundService X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3021b91(InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService, String str) {
        super(2, interfaceC4174fU);
        this.X = mayaForegroundService;
        this.Y = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3021b91) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3021b91 c3021b91 = new C3021b91(interfaceC4174fU, this.X, this.Y);
        c3021b91.W = obj;
        return c3021b91;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        long jElapsedRealtime;
        WU wu;
        NR1 nr1;
        int i;
        boolean z;
        XU xu = XU.O;
        int i2 = this.V;
        if (i2 == 0) {
            Gg3.i(obj);
            WU wu2 = (WU) this.W;
            NR1 nr1J = NR1.e0.j(this.X.getApplicationContext());
            jElapsedRealtime = SystemClock.elapsedRealtime();
            wu = wu2;
            nr1 = nr1J;
            i = 0;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = this.U;
            jElapsedRealtime = this.T;
            nr1 = this.S;
            wu = (WU) this.W;
            Gg3.i(obj);
            i = i3;
        }
        while (AbstractC8746wY2.j(wu)) {
            if ((nr1.B instanceof C1233Lw) || nr1.v()) {
                z = true;
            } else {
                BV1 bv1 = BV1.a;
                if (BV1.a()) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                i = 1;
            }
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            if ((!z && (i != 0 || jElapsedRealtime2 > 20000)) || jElapsedRealtime2 > 10800000) {
                break;
            }
            this.W = wu;
            this.S = nr1;
            this.T = jElapsedRealtime;
            this.U = i;
            this.V = 1;
            if (R03.b(1000L, this) == xu) {
                return xu;
            }
        }
        File file = AbstractC3806e6.a;
        String str = this.Y;
        if (str.length() == 0) {
            str = "-";
        }
        String str2 = i != 0 ? "seen" : "never";
        AbstractC3806e6.c("PUSH wake over id=" + ((Object) str) + " ring=" + str2 + " after " + ((SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000)) + "s");
        MayaForegroundService mayaForegroundService = this.X;
        GD0 gd0 = MayaForegroundService.T5;
        mayaForegroundService.v3();
        return UG2.a;
    }
}
