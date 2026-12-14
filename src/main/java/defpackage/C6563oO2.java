package defpackage;

/* JADX INFO: renamed from: oO2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6563oO2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ AO2 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6563oO2(AO2 ao2, int i, int i2) {
        super(0);
        this.P = i2;
        this.Q = ao2;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() throws Throwable {
        switch (this.P) {
            case 0:
                AO2.b(this.Q, this.R);
                break;
            case 1:
                AO2.b(this.Q, this.R);
                break;
            case 2:
                AO2.b(this.Q, this.R);
                break;
            case 3:
                AO2.b(this.Q, this.R);
                break;
            case 4:
                AO2.b(this.Q, this.R);
                break;
            case 5:
                AO2.b(this.Q, this.R);
                break;
            case 6:
                int i = this.R;
                AO2 ao2 = this.Q;
                if (ao2.t(250L, i, "deadline")) {
                    ao2.r3.incrementAndGet();
                }
                break;
            default:
                AO2.b(this.Q, this.R);
                break;
        }
        return UG2.a;
    }
}
