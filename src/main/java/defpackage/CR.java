package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class CR extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C8179uR Q;
    public final /* synthetic */ C8715wR R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC0035Ai0 T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CR(C8179uR c8179uR, C8715wR c8715wR, Context context, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = c8179uR;
        this.R = c8715wR;
        this.S = context;
        this.T = interfaceC0035Ai0;
        this.U = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() throws JSONException {
        switch (this.P) {
            case 0:
                C8179uR c8179uR = this.Q;
                C8715wR c8715wR = this.R;
                String strD = c8179uR.d(c8715wR);
                InterfaceC6123mk1 interfaceC6123mk1 = this.U;
                Context context = this.S;
                if (strD == null) {
                    interfaceC6123mk1.setValue(AbstractC8765wc3.h(context, R.string.shell_conn_no_oauth_app, c8715wR.b));
                } else if (AbstractC3702dh3.b(context, strD)) {
                    this.T.a();
                } else {
                    interfaceC6123mk1.setValue(AbstractC8765wc3.h(context, R.string.shell_conn_no_browser, new Object[0]));
                }
                break;
            default:
                C8179uR c8179uR2 = this.Q;
                C8715wR c8715wR2 = this.R;
                String strD2 = c8179uR2.d(c8715wR2);
                InterfaceC6123mk1 interfaceC6123mk2 = this.U;
                Context context2 = this.S;
                if (strD2 == null) {
                    interfaceC6123mk2.setValue(AbstractC8765wc3.h(context2, R.string.shell_conn_no_oauth_app, c8715wR2.b));
                } else if (AbstractC3702dh3.b(context2, strD2)) {
                    this.T.a();
                } else {
                    interfaceC6123mk2.setValue(AbstractC8765wc3.h(context2, R.string.shell_conn_no_browser, new Object[0]));
                }
                break;
        }
        return UG2.a;
    }
}
