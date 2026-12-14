package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XH extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ C8427vM R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XH(boolean z, float f, C8427vM c8427vM, int i, int i2) {
        super(2);
        this.P = z;
        this.Q = f;
        this.R = c8427vM;
        this.S = i;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.S | 1);
        float f = this.Q;
        C8427vM c8427vM = this.R;
        ZH.h(this.P, f, c8427vM, (C7639sQ) obj, iE, this.T);
        return UG2.a;
    }
}
