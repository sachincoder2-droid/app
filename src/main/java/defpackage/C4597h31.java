package defpackage;

/* JADX INFO: renamed from: h31, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4597h31 extends AbstractC4710hU {
    public I31 R;
    public Object S;
    public Object T;
    public boolean U;
    public /* synthetic */ Object V;
    public final /* synthetic */ I31 W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4597h31(I31 i31, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.W = i31;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return this.W.d(this, null, false);
    }
}
