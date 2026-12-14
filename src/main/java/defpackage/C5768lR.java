package defpackage;

/* JADX INFO: renamed from: lR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5768lR extends AbstractC4710hU {
    public C8179uR R;
    public C8715wR S;
    public C4698hR T;
    public C7750sp1 U;
    public long V;
    public long W;
    public /* synthetic */ Object X;
    public final /* synthetic */ C8179uR Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5768lR(C8179uR c8179uR, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = c8179uR;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        Object objB = this.Y.b(null, null, this);
        return objB == XU.O ? objB : new OU1(objB);
    }
}
