package defpackage;

/* JADX INFO: renamed from: Ov0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1542Ov0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0772Hk1 S;
    public C1750Qv0 T;
    public String U;
    public EnumC5024ie1 V;
    public long W;
    public long X;
    public int Y;
    public final /* synthetic */ C1750Qv0 Z;
    public final /* synthetic */ long a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ EnumC5024ie1 c0;
    public final /* synthetic */ long d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1542Ov0(C1750Qv0 c1750Qv0, long j, String str, EnumC5024ie1 enumC5024ie1, long j2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Z = c1750Qv0;
        this.a0 = j;
        this.b0 = str;
        this.c0 = enumC5024ie1;
        this.d0 = j2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1542Ov0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1542Ov0(this.Z, this.a0, this.b0, this.c0, this.d0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C1750Qv0 c1750Qv0;
        C0772Hk1 c0772Hk1;
        EnumC5024ie1 enumC5024ie1;
        long j;
        String str;
        long j2;
        XU xu = XU.O;
        int i = this.Y;
        if (i == 0) {
            Gg3.i(obj);
            c1750Qv0 = this.Z;
            c0772Hk1 = c1750Qv0.j;
            this.S = c0772Hk1;
            this.T = c1750Qv0;
            String str2 = this.b0;
            this.U = str2;
            EnumC5024ie1 enumC5024ie2 = this.c0;
            this.V = enumC5024ie2;
            long j3 = this.a0;
            this.W = j3;
            long j4 = this.d0;
            this.X = j4;
            this.Y = 1;
            if (c0772Hk1.d(this, null) == xu) {
                return xu;
            }
            enumC5024ie1 = enumC5024ie2;
            j = j3;
            str = str2;
            j2 = j4;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j5 = this.X;
            long j6 = this.W;
            EnumC5024ie1 enumC5024ie3 = this.V;
            String str3 = this.U;
            c1750Qv0 = this.T;
            c0772Hk1 = this.S;
            Gg3.i(obj);
            enumC5024ie1 = enumC5024ie3;
            j2 = j5;
            j = j6;
            str = str3;
        }
        try {
            C1750Qv0.b(c1750Qv0);
            boolean zQ = c1750Qv0.q(j, str, enumC5024ie1, j2);
            c1750Qv0.f();
            return Boolean.valueOf(zQ);
        } finally {
            c0772Hk1.f(null);
        }
    }
}
