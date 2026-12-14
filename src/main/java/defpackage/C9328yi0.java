package defpackage;

/* JADX INFO: renamed from: yi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9328yi0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9328yi0(String str, String str2, String str3, long j, long j2, int i) {
        super(2);
        this.P = str;
        this.Q = str2;
        this.R = str3;
        this.S = j;
        this.T = j2;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.U | 1);
        String str = this.Q;
        String str2 = this.R;
        V93.g(this.P, str, str2, this.S, this.T, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
