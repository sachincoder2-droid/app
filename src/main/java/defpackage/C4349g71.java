package defpackage;

import android.content.Context;
import com.getmaya.android.automation.MayaNotificationListener;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: g71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4349g71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ C5706lB1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4349g71(MayaForegroundService mayaForegroundService, C5706lB1 c5706lB1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
        this.T = c5706lB1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4349g71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4349g71(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
        Context applicationContext = this.S.getApplicationContext();
        C5706lB1 c5706lB1 = this.T;
        return C7324rE0.G(applicationContext, c5706lB1.a, c5706lB1.d);
    }
}
