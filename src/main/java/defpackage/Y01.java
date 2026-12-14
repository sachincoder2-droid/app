package defpackage;

import android.webkit.WebView;
import com.getmaya.android.ui.browser.BrowserActivity;

/* JADX INFO: loaded from: classes.dex */
public final class Y01 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ I01 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y01(I01 i01, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = i01;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((Y01) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new Y01(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WebView webView;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            I01 i01 = this.T;
            String str = this.U;
            this.S = 1;
            C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(this));
            c2181Uz.w();
            try {
                C3747dt c3747dtU = ((BrowserActivity) i01).u();
                if (c3747dtU == null || (webView = c3747dtU.e) == null) {
                    throw new IllegalStateException("no WebView".toString());
                }
                webView.evaluateJavascript(str, new X01(c2181Uz));
                obj = c2181Uz.u();
                if (obj == xu) {
                    return xu;
                }
            } catch (Exception unused) {
                if (c2181Uz.c()) {
                    c2181Uz.l(null);
                }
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
