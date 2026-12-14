package defpackage;

/* JADX INFO: renamed from: We1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2307We1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ long Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2307We1(EnumC4104fC1 enumC4104fC1, long j, boolean z, int i) {
        super(2);
        this.T = enumC4104fC1;
        this.Q = j;
        this.R = z;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.S | 1);
                boolean z = this.R;
                I3 i3 = (I3) ((InterfaceC0139Bi0) this.T);
                AbstractC7534s13.a(z, this.Q, i3, (C7639sQ) obj, iE);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.S | 1);
                long j = this.Q;
                boolean z2 = this.R;
                AbstractC5174jC1.b((EnumC4104fC1) this.T, j, z2, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2307We1(boolean z, long j, I3 i3, int i) {
        super(2);
        this.R = z;
        this.Q = j;
        this.T = i3;
        this.S = i;
    }
}
