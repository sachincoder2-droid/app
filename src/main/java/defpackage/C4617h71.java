package defpackage;

import android.os.SystemClock;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: h71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4617h71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4617h71(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4617h71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4617h71(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.S.U2;
        UG2 ug2 = UG2.a;
        if (j > 0 && jElapsedRealtime - this.S.U2 < 600000) {
            AbstractC3806e6.c("LIVE rotate skipped reason=canned-run recent");
            return ug2;
        }
        this.S.U2 = jElapsedRealtime;
        AbstractC3806e6.c("LIVE rotate reason=canned-run");
        MayaForegroundService.m3(this.S, 5000L, 0L, false, 6);
        return ug2;
    }
}
