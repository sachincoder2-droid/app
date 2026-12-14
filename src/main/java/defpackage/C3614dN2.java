package defpackage;

/* JADX INFO: renamed from: dN2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3614dN2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ double Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3614dN2(String str, double d, String str2, int i) {
        super(2);
        this.P = str;
        this.Q = d;
        this.R = str2;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.S | 1);
        double d = this.Q;
        String str = this.R;
        AbstractC6827pN2.d(this.P, d, str, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
