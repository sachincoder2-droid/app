package defpackage;

/* JADX INFO: renamed from: v5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8354v5 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ EnumC2025Tm P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8354v5(EnumC2025Tm enumC2025Tm, float f, boolean z, InterfaceC3170bi1 interfaceC3170bi1, int i) {
        super(2);
        this.P = enumC2025Tm;
        this.Q = f;
        this.R = z;
        this.S = interfaceC3170bi1;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        W83.c(this.P, this.Q, this.R, this.S, (C7639sQ) obj, Gf3.e(this.T | 1));
        return UG2.a;
    }
}
