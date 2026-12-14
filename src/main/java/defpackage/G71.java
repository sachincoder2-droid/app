package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class G71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ C5766lQ1 U;
    public final /* synthetic */ GB2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G71(MayaForegroundService mayaForegroundService, C5766lQ1 c5766lQ1, GB2 gb2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = c5766lQ1;
        this.V = gb2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((G71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new G71(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C6718oz0 c6718oz0 = C0508Ew1.p;
            Context applicationContext = this.T.getApplicationContext();
            String str = (String) this.U.O;
            String str2 = this.T.a3.O;
            GB2 gb2 = this.V;
            this.S = 1;
            obj = c6718oz0.m(applicationContext, str, str2, gb2, this);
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
