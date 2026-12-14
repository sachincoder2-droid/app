package defpackage;

/* JADX INFO: renamed from: mI1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6002mI1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6002mI1(int i, int i2, String str, boolean z, boolean z2) {
        super(2);
        this.P = str;
        this.Q = i;
        this.R = z;
        this.S = z2;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.T | 1);
        boolean z = this.R;
        boolean z2 = this.S;
        AbstractC6086mc3.e(this.P, this.Q, z, z2, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
