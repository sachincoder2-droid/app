package defpackage;

/* JADX INFO: renamed from: g21, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4324g21 extends AbstractC4710hU {
    public int R;
    public C5930m21 S;
    public String T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C5930m21 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4324g21(C5930m21 c5930m21, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = c5930m21;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.o(0, this, null);
    }
}
