package defpackage;

/* JADX INFO: renamed from: kT2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5511kT2 extends AbstractC4710hU {
    public ET2 R;
    public String S;
    public boolean T;
    public /* synthetic */ Object U;
    public final /* synthetic */ ET2 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5511kT2(ET2 et2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = et2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.w(this, null, false);
    }
}
