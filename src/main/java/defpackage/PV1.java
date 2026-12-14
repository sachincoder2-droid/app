package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PV1 extends AbstractC4710hU {
    public WV1 R;
    public /* synthetic */ Object S;
    public final /* synthetic */ WV1 T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PV1(WV1 wv1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.T = wv1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        return this.T.a(this);
    }
}
