package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EL extends AbstractC4710hU {
    public String R;
    public /* synthetic */ Object S;
    public final /* synthetic */ ML T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EL(ML ml, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.T = ml;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        return this.T.v(null, this);
    }
}
