package defpackage;

/* JADX INFO: renamed from: Xo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2450Xo0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ long P;
    public final /* synthetic */ InterfaceC3170bi1 Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2450Xo0(long j, InterfaceC3170bi1 interfaceC3170bi1, float f, int i) {
        super(2);
        this.P = j;
        this.Q = interfaceC3170bi1;
        this.R = f;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.S | 1);
        Bb3.a(this.R, iE, this.P, (C7639sQ) obj, this.Q);
        return UG2.a;
    }
}
