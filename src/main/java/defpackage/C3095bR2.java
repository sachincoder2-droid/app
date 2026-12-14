package defpackage;

/* JADX INFO: renamed from: bR2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3095bR2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5503kR2 S;
    public final /* synthetic */ YQ2 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3095bR2(C5503kR2 c5503kR2, YQ2 yq2, String str, String str2, String str3, String str4, boolean z, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5503kR2;
        this.T = yq2;
        this.U = str;
        this.V = str2;
        this.W = str3;
        this.X = str4;
        this.Y = z;
        this.Z = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3095bR2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3095bR2(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        Object obj2;
        Gg3.i(obj);
        C6039mR2 c6039mR2 = this.S.d;
        YQ2 yq2 = this.T;
        String str = this.U;
        String str2 = this.V;
        String str3 = this.W;
        String str4 = this.X;
        boolean z = this.Y;
        long j = this.Z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object obj3 = c6039mR2.b;
        synchronized (obj3) {
            try {
                c6039mR2.b();
                try {
                    long j2 = c6039mR2.f;
                    c6039mR2.f = j2 + 1;
                    obj2 = obj3;
                    try {
                        ZQ2 zq2 = new ZQ2(j2, yq2, AbstractC5868ln2.s0(str).toString(), AbstractC5868ln2.s0(str2).toString(), AbstractC5868ln2.s0(str3).toString(), AbstractC5868ln2.s0(str4).toString(), jCurrentTimeMillis, jCurrentTimeMillis + j, z, 0L);
                        AbstractC8159uM.w(c6039mR2.c, new C1873Sa(23, jCurrentTimeMillis), true);
                        c6039mR2.c.add(zq2);
                        c6039mR2.c();
                        return zq2;
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj2 = obj3;
                }
            } catch (Throwable th3) {
                th = th3;
                obj2 = obj3;
            }
        }
    }
}
