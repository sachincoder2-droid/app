package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FW extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Throwable S;
    public int T;
    public /* synthetic */ boolean U;
    public final /* synthetic */ PW V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FW(PW pw, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = pw;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((FW) r((InterfaceC4174fU) obj2, bool)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        FW fw = new FW(this.V, this.W, interfaceC4174fU);
        fw.U = ((Boolean) obj).booleanValue();
        return fw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r5v0 */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Throwable th;
        int iIntValue;
        ?? r0;
        ?? r1;
        AbstractC2128Ul2 abstractC2128Ul2;
        ?? r2;
        XU xu = XU.O;
        ?? r3 = this.T;
        PW pw = this.V;
        try {
            if (r3 == 0) {
                Gg3.i(obj);
                boolean z = this.U;
                this.U = z;
                this.T = 1;
                obj = PW.e(pw, z, this);
                r3 = z;
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (r3 != 1) {
                    if (r3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z2 = this.U;
                    th = this.S;
                    Gg3.i(obj);
                    r1 = z2;
                    iIntValue = ((Number) obj).intValue();
                    r0 = r1;
                    VN1 vn1 = new VN1(iIntValue, th);
                    r2 = r0;
                    abstractC2128Ul2 = vn1;
                    return new C5911ly1(abstractC2128Ul2, Boolean.valueOf((boolean) r2));
                }
                boolean z3 = this.U;
                Gg3.i(obj);
                r3 = z3;
            }
            abstractC2128Ul2 = (AbstractC2128Ul2) obj;
            r2 = r3;
        } catch (Throwable th2) {
            if (r3 != 0) {
                C1252Ma2 c1252Ma2F = pw.f();
                this.S = th2;
                this.U = r3;
                this.T = 2;
                Integer numA = c1252Ma2F.a();
                if (numA == xu) {
                    return xu;
                }
                r1 = r3;
                th = th2;
                obj = numA;
            } else {
                ?? r5 = r3;
                th = th2;
                iIntValue = this.W;
                r0 = r5 == true ? 1 : 0;
            }
            VN1 vn2 = new VN1(iIntValue, th);
            r2 = r0;
            abstractC2128Ul2 = vn2;
            return new C5911ly1(abstractC2128Ul2, Boolean.valueOf((boolean) r2));
        }
        return new C5911ly1(abstractC2128Ul2, Boolean.valueOf((boolean) r2));
    }
}
