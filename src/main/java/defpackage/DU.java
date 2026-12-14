package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DU extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DU(boolean z, GY gy, InterfaceC0139Bi0 interfaceC0139Bi0, boolean z2) {
        super(1);
        this.Q = z;
        this.S = gy;
        this.T = interfaceC0139Bi0;
        this.R = z2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        Object obj2 = this.T;
        Object obj3 = this.S;
        switch (this.P) {
            case 0:
                C0950Jd c0950Jd = (C0950Jd) obj;
                if (this.Q || !this.R) {
                    return Boolean.FALSE;
                }
                C3875eM0 c3875eM0 = (C3875eM0) obj3;
                AA2 aa2 = c3875eM0.e;
                C9263yU c9263yU = c3875eM0.t;
                UG2 ug2 = null;
                if (aa2 != null) {
                    C6775pA2 c6775pA2S = c3875eM0.d.s(AbstractC6820pM.i(new C1055Kd0(), new XM(c0950Jd, 1)));
                    aa2.a(null, c6775pA2S);
                    c9263yU.k(c6775pA2S);
                    ug2 = UG2.a;
                }
                if (ug2 == null) {
                    C6775pA2 c6775pA2 = (C6775pA2) obj2;
                    String str = c6775pA2.a.O;
                    int i = SA2.c;
                    long j = c6775pA2.b;
                    int i2 = (int) (j >> 32);
                    String string = AbstractC5868ln2.a0(str, i2, (int) (j & 4294967295L), c0950Jd).toString();
                    int length = c0950Jd.O.length() + i2;
                    c9263yU.k(new C6775pA2(Pa3.b(length, length), 4, string));
                }
                return Boolean.TRUE;
            default:
                return new C6343na2(this.Q, (GY) obj3, (EnumC6611oa2) obj, (InterfaceC0139Bi0) obj2, this.R);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DU(boolean z, boolean z2, C3875eM0 c3875eM0, C5137j42 c5137j42, C6775pA2 c6775pA2) {
        super(1);
        this.Q = z;
        this.R = z2;
        this.S = c3875eM0;
        this.T = c6775pA2;
    }
}
