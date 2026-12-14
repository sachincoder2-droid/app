package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TH extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6986pz0 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TH(C6986pz0 c6986pz0, String str, float f, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(2);
        this.P = c6986pz0;
        this.Q = str;
        this.R = f;
        this.S = interfaceC0035Ai0;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ZH.d(this.P, this.Q, this.R, this.S, (C7639sQ) obj, Gf3.e(this.T | 1));
        return UG2.a;
    }
}
