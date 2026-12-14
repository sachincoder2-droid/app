package defpackage;

/* JADX INFO: renamed from: w12, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8605w12 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long S;
    public int T;
    public /* synthetic */ long U;
    public final /* synthetic */ C9141y12 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8605w12(C9141y12 c9141y12, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c9141y12;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        long j = ((C5475kK2) obj).a;
        C8605w12 c8605w12 = new C8605w12(this.V, (InterfaceC4174fU) obj2);
        c8605w12.U = j;
        return c8605w12.u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8605w12 c8605w12 = new C8605w12(this.V, interfaceC4174fU);
        c8605w12.U = ((C5475kK2) obj).a;
        return c8605w12;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0074 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0075  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        long j;
        Object objB;
        Object objB2;
        long j2;
        long j3;
        Object objA;
        long j4;
        XU xu = XU.O;
        int i = this.T;
        C9141y12 c9141y12 = this.V;
        if (i != 0) {
            if (i == 1) {
                j = this.U;
                Gg3.i(obj);
                objB = obj;
            } else if (i == 2) {
                j2 = this.S;
                j = this.U;
                Gg3.i(obj);
                objB2 = obj;
                j3 = ((C5475kK2) objB2).a;
                C1923Sm1 c1923Sm1 = c9141y12.f;
                long jD = C5475kK2.d(j2, j3);
                this.U = j;
                this.S = j3;
                this.T = 3;
                objA = c1923Sm1.a(jD, j3, this);
                if (objA == xu) {
                    return xu;
                }
                j4 = j;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j5 = this.S;
                j4 = this.U;
                Gg3.i(obj);
                j3 = j5;
                objA = obj;
            }
            return new C5475kK2(C5475kK2.d(j4, C5475kK2.d(j3, ((C5475kK2) objA).a)));
        }
        Gg3.i(obj);
        j = this.U;
        C1923Sm1 c1923Sm2 = c9141y12.f;
        this.U = j;
        this.T = 1;
        objB = c1923Sm2.b(j, this);
        if (objB == xu) {
            return xu;
        }
        long jD2 = C5475kK2.d(j, ((C5475kK2) objB).a);
        this.U = j;
        this.S = jD2;
        this.T = 2;
        objB2 = c9141y12.b(jD2, this);
        if (objB2 == xu) {
            return xu;
        }
        j2 = jD2;
        j3 = ((C5475kK2) objB2).a;
        C1923Sm1 c1923Sm3 = c9141y12.f;
        long jD3 = C5475kK2.d(j2, j3);
        this.U = j;
        this.S = j3;
        this.T = 3;
        objA = c1923Sm3.a(jD3, j3, this);
        if (objA == xu) {
            return xu;
        }
        j4 = j;
        return new C5475kK2(C5475kK2.d(j4, C5475kK2.d(j3, ((C5475kK2) objA).a)));
    }
}
