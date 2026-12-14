package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class WR0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ long Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ String T;
    public final /* synthetic */ float U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WR0(int i, long j, ZR0 zr0, boolean z, String str, float f, InterfaceC0035Ai0 interfaceC0035Ai0, int i2) {
        super(2);
        this.R = i;
        this.Q = j;
        this.X = zr0;
        this.S = z;
        this.T = str;
        this.U = f;
        this.V = interfaceC0035Ai0;
        this.W = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.W | 1);
                boolean z = this.S;
                String str = this.T;
                XR0.b(this.R, this.Q, (ZR0) this.X, z, str, this.U, this.V, (C7639sQ) obj, iE);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.W | 1);
                boolean z2 = this.S;
                String str2 = this.T;
                AbstractC3156bf2.b((Integer) this.X, this.Q, this.R, z2, str2, this.U, this.V, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WR0(Integer num, long j, int i, boolean z, String str, float f, InterfaceC0035Ai0 interfaceC0035Ai0, int i2) {
        super(2);
        this.X = num;
        this.Q = j;
        this.R = i;
        this.S = z;
        this.T = str;
        this.U = f;
        this.V = interfaceC0035Ai0;
        this.W = i2;
    }
}
