package defpackage;

/* JADX INFO: renamed from: vO2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8438vO2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ AO2 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8438vO2(AO2 ao2, int i, int i2) {
        super(1);
        this.P = i2;
        this.Q = ao2;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                try {
                    AO2.h(this.Q, this.R);
                    break;
                } catch (Throwable unused) {
                }
                break;
            default:
                try {
                    AO2.h(this.Q, this.R);
                    break;
                } catch (Throwable unused2) {
                }
                break;
        }
        return UG2.a;
    }
}
