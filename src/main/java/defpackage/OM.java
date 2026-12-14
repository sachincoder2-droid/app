package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class OM extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ PM S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OM(PM pm, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = pm;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return this.S.p(null, this);
    }
}
