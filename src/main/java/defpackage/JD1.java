package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JD1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JD1(int i, int i2, int i3, boolean z) {
        super(2);
        this.P = i;
        this.Q = i2;
        this.R = z;
        this.S = i3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.S | 1);
        int i = this.Q;
        boolean z = this.R;
        MD1.e(this.P, i, z, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
