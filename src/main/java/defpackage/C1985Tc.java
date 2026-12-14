package defpackage;

import android.content.Context;
import android.view.View;

/* JADX INFO: renamed from: Tc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1985Tc extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ Context P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ AbstractC8175uQ R;
    public final /* synthetic */ LX1 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ View U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1985Tc(Context context, InterfaceC0139Bi0 interfaceC0139Bi0, C7104qQ c7104qQ, LX1 lx1, int i, View view) {
        super(0);
        this.P = context;
        this.Q = interfaceC0139Bi0;
        this.R = c7104qQ;
        this.S = lx1;
        this.T = i;
        this.U = view;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        InterfaceC1443Nw1 interfaceC1443Nw1 = (InterfaceC1443Nw1) this.U;
        return new OL2(this.P, this.Q, (C7104qQ) this.R, this.S, this.T, interfaceC1443Nw1).getLayoutNode();
    }
}
