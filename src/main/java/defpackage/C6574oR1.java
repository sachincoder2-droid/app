package defpackage;

/* JADX INFO: renamed from: oR1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6574oR1 extends AbstractC4710hU {
    public NR1 R;
    public Object S;
    public String T;
    public /* synthetic */ Object U;
    public final /* synthetic */ NR1 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6574oR1(NR1 nr1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = nr1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.u(this, null, null);
    }
}
