package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AK extends AbstractC4710hU {
    public HK R;
    public /* synthetic */ Object S;
    public final /* synthetic */ HK T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AK(HK hk, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.T = hk;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        return this.T.g(null, this);
    }
}
