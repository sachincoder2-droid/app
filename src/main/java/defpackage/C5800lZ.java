package defpackage;

/* JADX INFO: renamed from: lZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5800lZ extends AbstractC4710hU {
    public Object R;
    public Object S;
    public WZ1 T;
    public int U;
    public boolean V;
    public /* synthetic */ Object W;
    public final /* synthetic */ C7675sZ X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5800lZ(C7675sZ c7675sZ, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.X = c7675sZ;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.u(0, this, false);
    }
}
