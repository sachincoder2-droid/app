package defpackage;

import android.content.Context;
import com.getmaya.android.social.SocialAlarmReceiver;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: rh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7449rh2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ SocialAlarmReceiver S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7449rh2(SocialAlarmReceiver socialAlarmReceiver, Context context, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = socialAlarmReceiver;
        this.T = context;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7449rh2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7449rh2(this.S, this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [NU1] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        ?? nu1;
        Gg3.i(obj);
        Context context = this.T;
        C3639dU c3639dU = SocialAlarmReceiver.a;
        this.S.getClass();
        try {
            ArrayList<C3952ee1> arrayListV = C6630oe1.r.f(context).v();
            nu1 = new ArrayList(AbstractC7088qM.r(arrayListV, 10));
            for (C3952ee1 c3952ee1 : arrayListV) {
                nu1.add(new C1592Ph2(c3952ee1.b, c3952ee1.f, c3952ee1.c));
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Q50 q50 = Q50.O;
        boolean z = nu1 instanceof NU1;
        ?? r0 = nu1;
        if (z) {
            r0 = q50;
        }
        Set set = C1800Rh2.a;
        return C1800Rh2.b(this.U, (List) r0);
    }
}
