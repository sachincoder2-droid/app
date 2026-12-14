package defpackage;

/* JADX INFO: renamed from: mV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6054mV1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ AbstractC9537zV1 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ InterfaceC0035Ai0 T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ InterfaceC0035Ai0 W;
    public final /* synthetic */ InterfaceC0035Ai0 X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6054mV1(AbstractC9537zV1 abstractC9537zV1, boolean z, boolean z2, C4984iV1 c4984iV1, C5250jV1 c5250jV1, C5250jV1 c5250jV2, InterfaceC0035Ai0 interfaceC0035Ai0, C5250jV1 c5250jV3, C4984iV1 c4984iV2, int i) {
        super(2);
        this.P = abstractC9537zV1;
        this.Q = z;
        this.R = z2;
        this.S = c4984iV1;
        this.T = c5250jV1;
        this.U = c5250jV2;
        this.V = interfaceC0035Ai0;
        this.W = c5250jV3;
        this.X = c4984iV2;
        this.Y = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.Y | 1);
        C4984iV1 c4984iV1 = (C4984iV1) this.S;
        C5250jV1 c5250jV1 = (C5250jV1) this.T;
        C5250jV1 c5250jV2 = (C5250jV1) this.U;
        C5250jV1 c5250jV3 = (C5250jV1) this.W;
        C4984iV1 c4984iV2 = (C4984iV1) this.X;
        Jg3.e(this.P, this.Q, this.R, c4984iV1, c5250jV1, c5250jV2, this.V, c5250jV3, c4984iV2, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
