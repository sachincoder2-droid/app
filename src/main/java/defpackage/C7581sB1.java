package defpackage;

import android.content.Context;
import com.getmaya.android.automation.MayaNotificationListener;

/* JADX INFO: renamed from: sB1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7581sB1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7581sB1(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7581sB1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7581sB1(interfaceC4174fU, this.U, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        Context context = this.T;
        InterfaceC6123mk1 interfaceC6123mk1 = this.U;
        boolean z = true;
        if (i == 0) {
            Gg3.i(obj);
            interfaceC6123mk1.setValue(Boolean.FALSE);
            InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
            C7324rE0.t(context);
            this.S = 1;
            if (R03.b(2000L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        InterfaceC0139Bi0 interfaceC0139Bi1 = MayaNotificationListener.O;
        if (!C7324rE0.A(context) || (MayaNotificationListener.a0 && MayaNotificationListener.Z != null)) {
            z = false;
        }
        interfaceC6123mk1.setValue(Boolean.valueOf(z));
        return UG2.a;
    }
}
