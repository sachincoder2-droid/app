package defpackage;

/* JADX INFO: renamed from: bN2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3079bN2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ double Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3079bN2(String str, double d, int i) {
        super(2);
        this.P = str;
        this.Q = d;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.R | 1);
        AbstractC6827pN2.b(this.P, this.Q, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
