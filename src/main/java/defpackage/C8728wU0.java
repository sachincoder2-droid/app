package defpackage;

import android.widget.Toast;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: wU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8728wU0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MainActivity T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8728wU0(MainActivity mainActivity, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mainActivity;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8728wU0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8728wU0(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        MainActivity mainActivity = this.T;
        if (i == 0) {
            Gg3.i(obj);
            S72 s72D = S72.g.d(mainActivity.getApplicationContext());
            this.S = 1;
            obj = s72D.g(this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        if (((Number) obj).longValue() <= 0) {
            mainActivity.m0 = false;
            Toast.makeText(mainActivity, AbstractC8765wc3.h(mainActivity, R.string.system_free_minutes_over, new Object[0]), 1).show();
            C2544Yl2 c2544Yl2 = MayaForegroundService.t7;
            Boolean bool = Boolean.TRUE;
            c2544Yl2.getClass();
            c2544Yl2.j(null, bool);
        } else {
            C7324rE0 c7324rE0 = MainActivity.n0;
            mainActivity.o();
        }
        return UG2.a;
    }
}
