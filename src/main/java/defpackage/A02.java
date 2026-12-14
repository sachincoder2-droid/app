package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class A02 extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ J02 S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A02(J02 j02, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = j02;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return this.S.d(null, null, null, null, this);
    }
}
