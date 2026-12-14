package defpackage;

/* JADX INFO: renamed from: nO2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6295nO2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ AO2 Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ YM S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6295nO2(AO2 ao2, int i, YM ym, int i2) {
        super(0);
        this.P = i2;
        this.Q = ao2;
        this.R = i;
        this.S = ym;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                AO2.c(this.Q, this.R, this.S.a() - 1000);
                break;
            default:
                AO2.c(this.Q, this.R, this.S.a() - 1000);
                break;
        }
        return UG2.a;
    }
}
