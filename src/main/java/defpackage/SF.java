package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SF extends AbstractC4710hU {
    public XF R;
    public YF S;
    public AI T;
    public /* synthetic */ Object U;
    public final /* synthetic */ XF V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SF(XF xf, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = xf;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.k(0, false, false, this);
    }
}
