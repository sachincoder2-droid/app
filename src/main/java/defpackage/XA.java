package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XA extends AbstractC4710hU {
    public Object R;
    public boolean S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C4098fB U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XA(C4098fB c4098fB, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.U = c4098fB;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return this.U.j(null, false, this);
    }
}
