package defpackage;

import com.getmaya.android.automation.MayaNotificationListener;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: d81, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3551d81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3551d81(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3551d81 c3551d81 = (C3551d81) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c3551d81.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3551d81(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
        C7324rE0.t(this.S.getApplicationContext());
        return UG2.a;
    }
}
