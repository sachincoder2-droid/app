package defpackage;

/* JADX INFO: renamed from: gU1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4444gU1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0772Hk1 S;
    public C4503gh1 T;
    public String U;
    public long V;
    public int W;
    public final /* synthetic */ C4503gh1 X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4444gU1(C4503gh1 c4503gh1, long j, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = c4503gh1;
        this.Y = j;
        this.Z = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4444gU1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4444gU1(this.X, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C4503gh1 c4503gh1;
        C0772Hk1 c0772Hk1;
        String str;
        long j;
        XU xu = XU.O;
        int i = this.W;
        if (i == 0) {
            Gg3.i(obj);
            c4503gh1 = this.X;
            c0772Hk1 = c4503gh1.g;
            long j2 = this.Y;
            String str2 = this.Z;
            this.S = c0772Hk1;
            this.T = c4503gh1;
            this.U = str2;
            this.V = j2;
            this.W = 1;
            if (c0772Hk1.d(this, null) == xu) {
                return xu;
            }
            str = str2;
            j = j2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.V;
            str = this.U;
            c4503gh1 = this.T;
            c0772Hk1 = this.S;
            Gg3.i(obj);
        }
        try {
            if (j == c4503gh1.h) {
                Bb3.o(c4503gh1.b, str);
            }
            return UG2.a;
        } finally {
            c0772Hk1.f(null);
        }
    }
}
