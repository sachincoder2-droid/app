package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LC extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ PC S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LC(PC pc, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = pc;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return this.S.f(this);
    }
}
