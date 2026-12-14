package defpackage;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: renamed from: Ks, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1114Ks implements InterfaceC0178Bs {
    public final /* synthetic */ InterfaceC4458gY O;

    public C1114Ks(InterfaceC4458gY interfaceC4458gY) {
        this.O = interfaceC4458gY;
    }

    @Override // defpackage.InterfaceC0178Bs
    public final Object T(AbstractC0472En1 abstractC0472En1, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        View viewP = T03.p(this.O);
        long jT = abstractC0472En1.T(0L);
        C6298nP1 c6298nP1 = (C6298nP1) interfaceC0035Ai0.a();
        C6298nP1 c6298nP1L = c6298nP1 != null ? c6298nP1.l(jT) : null;
        if (c6298nP1L != null) {
            viewP.requestRectangleOnScreen(new Rect((int) c6298nP1L.a, (int) c6298nP1L.b, (int) c6298nP1L.c, (int) c6298nP1L.d), false);
        }
        return UG2.a;
    }
}
