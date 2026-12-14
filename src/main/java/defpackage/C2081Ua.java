package defpackage;

/* JADX INFO: renamed from: Ua, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2081Ua extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ ZZ Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2081Ua(ZZ zz, int i) {
        super(1);
        this.P = i;
        this.Q = zz;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                ZZ zz = this.Q;
                zz.show();
                return new P2(zz, 2);
            default:
                ZZ zz2 = this.Q;
                if (zz2.S.a) {
                    zz2.R.a();
                }
                return UG2.a;
        }
    }
}
