package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class RJ1 extends AbstractC4710hU {
    public Context R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C7191qj1 T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RJ1(C7191qj1 c7191qj1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.T = c7191qj1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        return this.T.N(this, null, null);
    }
}
