package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class TC implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int O;
    public final /* synthetic */ AbstractC6099mf1 P;

    public /* synthetic */ TC(AbstractC6099mf1 abstractC6099mf1, int i) {
        this.O = i;
        this.P = abstractC6099mf1;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.O) {
            case 0:
                WC wc = (WC) this.P;
                if (wc.k()) {
                    ArrayList arrayList = wc.W;
                    if (arrayList.size() > 0 && !((VC) arrayList.get(0)).a.i0) {
                        View view = wc.d0;
                        if (view != null && view.isShown()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((VC) it.next()).a.a();
                            }
                        } else {
                            wc.dismiss();
                        }
                        break;
                    }
                }
                break;
            default:
                ViewOnKeyListenerC2228Vk2 viewOnKeyListenerC2228Vk2 = (ViewOnKeyListenerC2228Vk2) this.P;
                if (viewOnKeyListenerC2228Vk2.k() && !viewOnKeyListenerC2228Vk2.W.i0) {
                    View view2 = viewOnKeyListenerC2228Vk2.b0;
                    if (view2 != null && view2.isShown()) {
                        viewOnKeyListenerC2228Vk2.W.a();
                    } else {
                        viewOnKeyListenerC2228Vk2.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
