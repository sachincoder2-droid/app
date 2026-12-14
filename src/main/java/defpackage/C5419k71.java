package defpackage;

import android.os.SystemClock;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: renamed from: k71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5419k71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5419k71(InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService, String str) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5419k71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5419k71(interfaceC4174fU, this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        Gg3.i(obj);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.S.V2 > 0 && jElapsedRealtime - this.S.V2 < 600000) {
            str = "recent";
        } else if (this.S.x1) {
            str = "training";
        } else {
            str = this.S.n2() ? "call" : null;
        }
        UG2 ug2 = UG2.a;
        if (str != null) {
            File file = AbstractC3806e6.a;
            AbstractC7896tN0.l("LIVE rotate skipped reason=refusal-loop tool=", this.T, " why=", str);
            return ug2;
        }
        this.S.V2 = jElapsedRealtime;
        File file2 = AbstractC3806e6.a;
        PU1.f("LIVE rotate reason=refusal-loop tool=", this.T);
        MayaForegroundService.m3(this.S, 5000L, 0L, false, 6);
        return ug2;
    }
}
