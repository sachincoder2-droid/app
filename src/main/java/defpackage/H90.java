package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class H90 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ CA Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ float S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H90(boolean z, CA ca, boolean z2, float f, int i) {
        super(2);
        this.P = z;
        this.Q = ca;
        this.R = z2;
        this.S = f;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.T | 1);
        boolean z = this.R;
        float f = this.S;
        M90.e(this.P, this.Q, z, f, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
