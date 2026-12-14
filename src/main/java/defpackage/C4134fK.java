package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.getmaya.android.R;

/* JADX INFO: renamed from: fK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4134fK extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ HK T;
    public final /* synthetic */ C3064bK U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ C8322uy1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4134fK(HK hk, C3064bK c3064bK, Context context, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = hk;
        this.U = c3064bK;
        this.V = context;
        this.W = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4134fK) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4134fK(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            obj = this.T.j(this.U, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            Context context = this.V;
            Toast.makeText(context, AbstractC8765wc3.h(context, R.string.toolsui_code_share_failed, new Object[0]), 0).show();
            C8322uy1 c8322uy1 = this.W;
            Jh3.d(c8322uy1.h() + 1, c8322uy1);
        }
        return UG2.a;
    }
}
