package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EW extends AbstractC4710hU {
    public PW R;
    public AbstractC2128Ul2 S;
    public boolean T;
    public /* synthetic */ Object U;
    public final /* synthetic */ PW V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EW(PW pw, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = pw;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return PW.b(this.V, false, this);
    }
}
