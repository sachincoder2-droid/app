package defpackage;

/* JADX INFO: renamed from: Dn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0368Dn1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ AbstractC0472En1 Q;
    public final /* synthetic */ AbstractC2902ai1 R;
    public final /* synthetic */ InterfaceC0160Bn1 S;
    public final /* synthetic */ long T;
    public final /* synthetic */ C2250Vq0 U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ float X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0368Dn1(AbstractC0472En1 abstractC0472En1, AbstractC2902ai1 abstractC2902ai1, InterfaceC0160Bn1 interfaceC0160Bn1, long j, C2250Vq0 c2250Vq0, boolean z, boolean z2, float f, int i) {
        super(0);
        this.P = i;
        this.Q = abstractC0472En1;
        this.R = abstractC2902ai1;
        this.S = interfaceC0160Bn1;
        this.T = j;
        this.U = c2250Vq0;
        this.V = z;
        this.W = z2;
        this.X = f;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                AbstractC2902ai1 abstractC2902ai1A = AbstractC7832t73.a(this.R, this.S.e());
                boolean z = this.W;
                AbstractC0472En1 abstractC0472En1 = this.Q;
                InterfaceC0160Bn1 interfaceC0160Bn1 = this.S;
                long j = this.T;
                C2250Vq0 c2250Vq0 = this.U;
                boolean z2 = this.V;
                if (abstractC2902ai1A == null) {
                    abstractC0472En1.e1(interfaceC0160Bn1, j, c2250Vq0, z2, z);
                } else {
                    abstractC0472En1.getClass();
                    float f = this.X;
                    c2250Vq0.e(abstractC2902ai1A, f, z, new C0368Dn1(abstractC0472En1, abstractC2902ai1A, interfaceC0160Bn1, j, c2250Vq0, z2, z, f, 0));
                }
                break;
            default:
                this.Q.q1(AbstractC7832t73.a(this.R, this.S.e()), this.S, this.T, this.U, this.V, this.W, this.X);
                break;
        }
        return UG2.a;
    }
}
