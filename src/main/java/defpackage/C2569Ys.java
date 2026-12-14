package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;

/* JADX INFO: renamed from: Ys, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2569Ys extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ BrowserActivity P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ C6986pz0 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ InterfaceC0035Ai0 T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2569Ys(BrowserActivity browserActivity, int i, C6986pz0 c6986pz0, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, int i2, int i3) {
        super(2);
        this.P = browserActivity;
        this.Q = i;
        this.R = c6986pz0;
        this.S = z;
        this.T = interfaceC0035Ai0;
        this.U = i2;
        this.V = i3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.U | 1);
        boolean z = this.S;
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.T;
        BrowserActivity.n(this.P, this.Q, this.R, z, interfaceC0035Ai0, (C7639sQ) obj, iE, this.V);
        return UG2.a;
    }
}
