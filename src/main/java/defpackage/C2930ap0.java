package defpackage;

/* JADX INFO: renamed from: ap0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2930ap0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ long P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2930ap0(long j, float f, float f2, InterfaceC3170bi1 interfaceC3170bi1, int i) {
        super(2);
        this.P = j;
        this.Q = f;
        this.R = f2;
        this.S = interfaceC3170bi1;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Bb3.c(this.P, this.Q, this.R, this.S, (C7639sQ) obj, Gf3.e(this.T | 1));
        return UG2.a;
    }
}
