package defpackage;

import android.content.Context;
import com.getmaya.android.social.SocialAlarmReceiver;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: qh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7182qh2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ SocialAlarmReceiver T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ C1696Qh2 V;
    public final /* synthetic */ EnumC3647dW W;
    public final /* synthetic */ int X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ ArrayList Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7182qh2(SocialAlarmReceiver socialAlarmReceiver, Context context, C1696Qh2 c1696Qh2, EnumC3647dW enumC3647dW, int i, List list, ArrayList arrayList, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = socialAlarmReceiver;
        this.U = context;
        this.V = c1696Qh2;
        this.W = enumC3647dW;
        this.X = i;
        this.Y = list;
        this.Z = arrayList;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7182qh2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7182qh2(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            obj = SocialAlarmReceiver.c(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
