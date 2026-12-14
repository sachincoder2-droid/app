package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: renamed from: a91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2753a91 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2753a91(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2753a91) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2753a91(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C2544Yl2 c2544Yl2 = MayaForegroundService.h6;
        EnumC5004ia1 enumC5004ia1 = EnumC5004ia1.P;
        c2544Yl2.getClass();
        c2544Yl2.j(null, enumC5004ia1);
        boolean z = this.S.o2;
        UG2 ug2 = UG2.a;
        if (z) {
            return ug2;
        }
        boolean z2 = this.S.P3;
        MayaForegroundService mayaForegroundService = this.S;
        int i = mayaForegroundService.P != null ? 1 : 0;
        mayaForegroundService.P3 = false;
        C2020Tk2 c2020Tk2 = this.S.Q3;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        C3937eb1 c3937eb1 = this.S.P;
        if (c3937eb1 != null) {
            c3937eb1.F0(true);
        }
        MayaForegroundService mayaForegroundService2 = this.S;
        mayaForegroundService2.P = null;
        SD0 sd0 = mayaForegroundService2.i2;
        if (sd0 != null && sd0.c() && (i != 0 || z2)) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("LIVE reconnect-now cancelled an unfinished start-up had_session=" + i + " parked=" + (z2 ? 1 : 0));
            SD0 sd1 = this.S.i2;
            if (sd1 != null) {
                sd1.g(null);
            }
            this.S.i2 = null;
        }
        MayaForegroundService.G3(this.S, true, false, 2);
        return ug2;
    }
}
