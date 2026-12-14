package defpackage;

import android.content.Context;
import com.getmaya.android.social.SocialAlarmReceiver;

/* JADX INFO: renamed from: th2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7985th2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ SocialAlarmReceiver T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ C2528Yh2 V;
    public final /* synthetic */ C2424Xh2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7985th2(SocialAlarmReceiver socialAlarmReceiver, Context context, C2528Yh2 c2528Yh2, C2424Xh2 c2424Xh2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = socialAlarmReceiver;
        this.U = context;
        this.V = c2528Yh2;
        this.W = c2424Xh2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7985th2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7985th2(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (SocialAlarmReceiver.b(this.T, this.U, this.V, this.W, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
