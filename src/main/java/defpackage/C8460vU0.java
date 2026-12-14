package defpackage;

import android.content.Intent;
import com.getmaya.android.MainActivity;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: vU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8460vU0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MainActivity T;
    public final /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8460vU0(MainActivity mainActivity, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mainActivity;
        this.U = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8460vU0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8460vU0(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        MainActivity mainActivity = this.T;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C8192uU0 c8192uU0 = new C8192uU0(mainActivity, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c8192uU0, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        AbstractC9204yF0 abstractC9204yF0 = (AbstractC9204yF0) obj;
        boolean z = abstractC9204yF0 instanceof C8668wF0;
        UG2 ug2 = UG2.a;
        if (!z) {
            GD0 gd0 = MayaForegroundService.T5;
            C0432Ed1 c0432Ed1 = C8648wA0.a;
            if (C8648wA0.a() ? false : !S72.g.d(mainActivity.getApplicationContext()).s()) {
                GD0.y(mainActivity);
                return ug2;
            }
            GD0.G(mainActivity, new Intent(mainActivity, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.USER_START").putExtra("com.getmaya.android.extra.IN_APP", true).putExtra("com.getmaya.android.extra.CUT_TAP", this.U));
            return ug2;
        }
        C3639dU c3639dU = AbstractC1698Qi0.a;
        AbstractC1698Qi0.b(mainActivity.getApplicationContext(), "KEYGATE start turned away from=mic reason=" + ((C8668wF0) abstractC9204yF0).a.O + " lease=not-asked");
        AbstractC7065qG0.b("mic");
        return ug2;
    }
}
