package defpackage;

/* JADX INFO: renamed from: bo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3194bo0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC3170bi1 Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3194bo0(String str, InterfaceC3170bi1 interfaceC3170bi1, float f, int i, int i2) {
        super(2);
        this.P = str;
        this.Q = interfaceC3170bi1;
        this.R = f;
        this.S = i;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.S | 1);
        InterfaceC3170bi1 interfaceC3170bi1 = this.Q;
        float f = this.R;
        AbstractC6885pb3.c(this.P, interfaceC3170bi1, f, (C7639sQ) obj, iE, this.T);
        return UG2.a;
    }
}
