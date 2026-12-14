package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SP2 extends AbstractC4710hU {
    public Object R;
    public String S;
    public String T;
    public boolean U;
    public boolean V;
    public /* synthetic */ Object W;
    public final /* synthetic */ UP2 X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SP2(UP2 up2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.X = up2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return UP2.e(this.X, null, null, false, false, this);
    }
}
