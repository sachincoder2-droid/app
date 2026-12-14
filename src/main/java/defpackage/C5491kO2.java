package defpackage;

/* JADX INFO: renamed from: kO2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5491kO2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ AO2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5491kO2(AO2 ao2, int i) {
        super(1);
        this.P = i;
        this.Q = ao2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.getClass();
                AO2.N0((String) obj);
                return UG2.a;
            case 1:
                EnumC4483gd1 enumC4483gd1 = (EnumC4483gd1) obj;
                if (enumC4483gd1 != this.Q.V0) {
                    this.Q.V0 = enumC4483gd1;
                    AO2.N0("BARGE setting mode=" + enumC4483gd1.O + " route_taken=" + this.Q.X0);
                }
                return UG2.a;
            case 2:
                this.Q.d.k((byte[]) obj);
                return UG2.a;
            case 3:
                int iIntValue = ((Number) obj).intValue();
                AO2 ao2 = this.Q;
                YM ym = ao2.r2;
                if (ym != null && ym.h && ao2.l0(250L)) {
                    try {
                        YM ym2 = ao2.r2;
                        if (ym2 != null && ao2.f4 == 3 && !ao2.O3 && ym2.f == iIntValue && ym2.g && !ym2.j && ym2.h && !ym2.i) {
                            ym2.i = true;
                            int i = ao2.L3;
                            ao2.J3.unlock();
                            ao2.j(1L, new C6563oO2(ao2, i, 7));
                        } else {
                            ao2.J3.unlock();
                        }
                    } catch (Throwable th) {
                        ao2.J3.unlock();
                        throw th;
                    }
                }
                return UG2.a;
            case 4:
                this.Q.j0("pause: ".concat((String) obj), true);
                return UG2.a;
            default:
                this.Q.getClass();
                AO2.N0((String) obj);
                return UG2.a;
        }
    }
}
