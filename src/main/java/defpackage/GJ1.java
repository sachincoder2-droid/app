package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GJ1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ C5498kQ1 P;
    public final /* synthetic */ HJ1 Q;
    public final /* synthetic */ C2765aC0 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GJ1(C5498kQ1 c5498kQ1, HJ1 hj1, C2765aC0 c2765aC0, long j, long j2) {
        super(0);
        this.P = c5498kQ1;
        this.Q = hj1;
        this.R = c2765aC0;
        this.S = j;
        this.T = j2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        HJ1 hj1 = this.Q;
        JJ1 positionProvider = hj1.getPositionProvider();
        EnumC8144uI0 parentLayoutDirection = hj1.getParentLayoutDirection();
        this.P.O = positionProvider.a(this.R, this.S, parentLayoutDirection, this.T);
        return UG2.a;
    }
}
