package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VR2 extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ C4705hS2 S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VR2(C4705hS2 c4705hS2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = c4705hS2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return this.S.e(this);
    }
}
