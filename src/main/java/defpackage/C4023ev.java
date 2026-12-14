package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: ev, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4023ev extends AbstractC4710hU {
    public C4291fv R;
    public Context S;
    public boolean T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C4291fv V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4023ev(C4291fv c4291fv, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = c4291fv;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.e(this, null, false);
    }
}
