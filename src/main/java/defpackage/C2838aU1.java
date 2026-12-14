package defpackage;

/* JADX INFO: renamed from: aU1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2838aU1 extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ C4176fU1 S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2838aU1(C4176fU1 c4176fU1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = c4176fU1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return this.S.f(this, null, false);
    }
}
