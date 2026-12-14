package defpackage;

import com.getmaya.android.R;
import com.getmaya.android.connectors.OAuthRedirectActivity;
import java.io.File;
import java.util.Map;

/* JADX INFO: renamed from: up1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8286up1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ OAuthRedirectActivity T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ Map X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8286up1(OAuthRedirectActivity oAuthRedirectActivity, String str, String str2, String str3, FU0 fu0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = oAuthRedirectActivity;
        this.U = str;
        this.V = str2;
        this.W = str3;
        this.X = fu0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8286up1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8286up1(this.T, this.U, this.V, this.W, (FU0) this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objE;
        XU xu = XU.O;
        int i = this.S;
        OAuthRedirectActivity oAuthRedirectActivity = this.T;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C8179uR c8179uRI = C8179uR.c.I(oAuthRedirectActivity.getApplicationContext());
                String str = this.U;
                String str2 = this.V;
                String str3 = this.W;
                Map map = this.X;
                this.S = 1;
                objE = c8179uRI.e(str, str2, str3, (FU0) map, this);
                if (objE == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
                objE = ((OU1) obj).O;
            }
            if (!(objE instanceof NU1)) {
                String strH = AbstractC8765wc3.h(oAuthRedirectActivity, R.string.system_oauth_connected, (String) objE);
                int i2 = OAuthRedirectActivity.O;
                oAuthRedirectActivity.c(strH);
            }
            Throwable thA = OU1.a(objE);
            if (thA != null) {
                String message = thA.getMessage();
                if (message == null) {
                    message = AbstractC8765wc3.h(oAuthRedirectActivity, R.string.system_oauth_failed, new Object[0]);
                }
                int i3 = OAuthRedirectActivity.O;
                oAuthRedirectActivity.c(message);
            }
        } catch (Exception e) {
            File file = AbstractC3806e6.a;
            PU1.f("CONNECTOR oauth completion threw: ", e.getMessage());
            String strH2 = AbstractC8765wc3.h(oAuthRedirectActivity, R.string.system_oauth_failed, new Object[0]);
            int i4 = OAuthRedirectActivity.O;
            oAuthRedirectActivity.c(strH2);
        }
        return UG2.a;
    }
}
