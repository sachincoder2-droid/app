package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;
import java.util.Iterator;

/* JADX INFO: renamed from: et, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4015et extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ BrowserActivity Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4015et(BrowserActivity browserActivity, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(0);
        this.P = i;
        this.Q = browserActivity;
        this.R = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                BrowserActivity browserActivity = this.Q;
                C2628Zg2 c2628Zg2 = browserActivity.j0;
                AbstractC5650l0 abstractC5650l0 = c2628Zg2.h().c;
                c2628Zg2.clear();
                Iterator<E> it = abstractC5650l0.iterator();
                while (it.hasNext()) {
                    BrowserActivity.s((C3747dt) it.next());
                }
                browserActivity.q("https://www.google.com/", false);
                this.R.a();
                break;
            default:
                this.Q.q("https://www.google.com/", false);
                this.R.a();
                break;
        }
        return UG2.a;
    }
}
