package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;
import java.util.Set;

/* JADX INFO: renamed from: at, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2945at extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ BrowserActivity Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2945at(BrowserActivity browserActivity, int i) {
        super(0);
        this.P = i;
        this.Q = browserActivity;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        BrowserActivity browserActivity = this.Q;
        switch (this.P) {
            case 0:
                Set set = BrowserActivity.q0;
                C3747dt c3747dtU = browserActivity.u();
                if (c3747dtU != null) {
                    browserActivity.t(c3747dtU).loadUrl("https://www.google.com/");
                }
                return ug2;
            case 1:
                browserActivity.moveTaskToBack(true);
                return ug2;
            default:
                return browserActivity.getSharedPreferences("maya_browser", 0);
        }
    }
}
