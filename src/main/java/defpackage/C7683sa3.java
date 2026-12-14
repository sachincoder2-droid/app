package defpackage;

/* JADX INFO: renamed from: sa3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7683sa3 extends M33 implements InterfaceC3003b53 {
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7683sa3(int i, W33 w33) {
        super(w33);
        this.Q = i;
    }

    @Override // defpackage.M33
    public /* bridge */ /* synthetic */ W33 d() {
        switch (this.Q) {
            case 0:
                return h();
            default:
                return super.d();
        }
    }

    @Override // defpackage.M33
    public /* bridge */ /* synthetic */ AbstractC7539s23 e() {
        switch (this.Q) {
            case 0:
                return h();
            default:
                return super.e();
        }
    }

    @Override // defpackage.M33
    public void g() {
        switch (this.Q) {
            case 0:
                super.g();
                W33 w33 = this.P;
                if (((P33) w33).zzb != C33.d) {
                    P33 p33 = (P33) w33;
                    p33.zzb = p33.zzb.clone();
                }
                break;
            default:
                super.g();
                break;
        }
    }

    public P33 h() {
        if (!((P33) this.P).k()) {
            return (P33) this.P;
        }
        ((P33) this.P).zzb.d();
        return (P33) super.d();
    }
}
