package defpackage;

/* JADX INFO: renamed from: Fr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0593Fr2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C0697Gr2 P;
    public final /* synthetic */ InterfaceC3170bi1 Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ long S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0593Fr2(C0697Gr2 c0697Gr2, InterfaceC3170bi1 interfaceC3170bi1, float f, long j, int i) {
        super(2);
        this.P = c0697Gr2;
        this.Q = interfaceC3170bi1;
        this.R = f;
        this.S = j;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.T | 1);
        C0697Gr2 c0697Gr2 = this.P;
        c0697Gr2.a(this.R, iE, this.S, (C7639sQ) obj, this.Q);
        return UG2.a;
    }
}
