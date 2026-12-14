package defpackage;

/* JADX INFO: renamed from: Zp2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2664Zp2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ long T;
    public final /* synthetic */ C3204bq2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2664Zp2(long j, InterfaceC4174fU interfaceC4174fU, C3204bq2 c3204bq2) {
        super(2, interfaceC4174fU);
        this.T = j;
        this.U = c3204bq2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2664Zp2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2664Zp2(this.T, interfaceC4174fU, this.U);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC2077Tz interfaceC2077Tz;
        XU xu = XU.O;
        int i = this.S;
        long j = this.T;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            interfaceC2077Tz = this.U.Q;
            if (interfaceC2077Tz != null) {
                interfaceC2077Tz.l(new NU1(new C8149uJ1(j)));
            }
            return UG2.a;
        }
        Gg3.i(obj);
        this.S = 1;
        if (R03.b(j - 1, this) == xu) {
            return xu;
        }
        this.S = 2;
        if (R03.b(1L, this) == xu) {
            return xu;
        }
        interfaceC2077Tz = this.U.Q;
        if (interfaceC2077Tz != null) {
            interfaceC2077Tz.l(new NU1(new C8149uJ1(j)));
        }
        return UG2.a;
    }
}
