package defpackage;

/* JADX INFO: renamed from: Na, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1353Na extends AbstractC4710hU {
    public ViewOnAttachStateChangeListenerC1457Oa R;
    public C1533Ot S;
    public /* synthetic */ Object T;
    public final /* synthetic */ ViewOnAttachStateChangeListenerC1457Oa U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1353Na(ViewOnAttachStateChangeListenerC1457Oa viewOnAttachStateChangeListenerC1457Oa, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.U = viewOnAttachStateChangeListenerC1457Oa;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return this.U.a(this);
    }
}
