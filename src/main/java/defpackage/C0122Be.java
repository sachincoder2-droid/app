package defpackage;

/* JADX INFO: renamed from: Be, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0122Be extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ long S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0122Be(int i, int i2, int i3, long j, String str) {
        super(2);
        this.P = i3;
        this.Q = i;
        this.R = str;
        this.S = j;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.T | 1);
                String str = (String) this.R;
                long j = this.S;
                Pa3.c(this.Q, str, j, (C7639sQ) obj, iE);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.T | 1);
                String str2 = (String) this.R;
                long j2 = this.S;
                G03.b(this.Q, str2, j2, (C7639sQ) obj, iE2);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.T | 1);
                int i = this.Q;
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.R;
                AbstractC8646w93.a(this.S, i, interfaceC0035Ai0, (C7639sQ) obj, iE3);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0122Be(int i, int i2, long j, InterfaceC0035Ai0 interfaceC0035Ai0) {
        super(2);
        this.P = 2;
        this.S = j;
        this.Q = i;
        this.R = interfaceC0035Ai0;
        this.T = i2;
    }
}
