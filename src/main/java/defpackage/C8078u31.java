package defpackage;

/* JADX INFO: renamed from: u31, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8078u31 extends AbstractC4710hU {
    public boolean R;
    public boolean S;
    public I31 T;
    public String U;
    public int V;
    public long W;
    public /* synthetic */ Object X;
    public final /* synthetic */ I31 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8078u31(I31 i31, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = i31;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.k(false, false, this);
    }
}
