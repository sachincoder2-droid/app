package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: Zu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2682Zu0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ C8030ts1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2682Zu0(Context context, C8030ts1 c8030ts1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = c8030ts1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2682Zu0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2682Zu0 c2682Zu0 = new C2682Zu0(this.U, this.V, interfaceC4174fU);
        c2682Zu0.T = obj;
        return c2682Zu0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Object nu2;
        XU xu = XU.O;
        int i = this.S;
        Context context = this.U;
        try {
            if (i == 0) {
                Gg3.i(obj);
                WU wu = (WU) this.T;
                C8030ts1 c8030ts1 = this.V;
                C2363Ws1 c2363Ws1 = C2363Ws1.a;
                File file = c8030ts1.b;
                this.T = wu;
                this.S = 1;
                obj = AbstractC5030if3.h(AbstractC5651l00.b, new C2051Ts1(context, file, C7884tK0.W, null), this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = (InterfaceC0804Hs1) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        InterfaceC0804Hs1 interfaceC0804Hs1 = (InterfaceC0804Hs1) (nu1 instanceof NU1 ? null : nu1);
        C4545gr1 c4545gr1 = C4545gr1.a;
        C4545gr1.h(context);
        try {
            C2363Ws1 c2363Ws2 = C2363Ws1.a;
            nu2 = C2363Ws1.h(context);
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        Q50 q50 = Q50.O;
        if (nu2 instanceof NU1) {
            nu2 = q50;
        }
        return new C5911ly1(interfaceC0804Hs1, nu2);
    }
}
