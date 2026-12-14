package defpackage;

/* JADX INFO: renamed from: aj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2908aj2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6887pc0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ int V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2908aj2(C6887pc0 c6887pc0, String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c6887pc0;
        this.T = str;
        this.U = str2;
        this.V = i;
        this.W = z;
        this.X = z2;
        this.Y = z3;
        this.Z = z4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2908aj2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2908aj2(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return this.S.h(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z);
    }
}
