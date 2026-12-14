package defpackage;

/* JADX INFO: renamed from: zv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9649zv0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC2799aK2 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C1750Qv0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9649zv0(InterfaceC2799aK2 interfaceC2799aK2, String str, C1750Qv0 c1750Qv0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC2799aK2;
        this.U = str;
        this.V = c1750Qv0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9649zv0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9649zv0 c9649zv0 = new C9649zv0(this.T, this.U, this.V, interfaceC4174fU);
        c9649zv0.S = obj;
        return c9649zv0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        long jNanoTime = System.nanoTime();
        try {
            nu1 = this.T.o0(this.U);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        float[] fArr = (float[]) nu1;
        if (fArr == null) {
            return null;
        }
        C1750Qv0 c1750Qv0 = this.V;
        InterfaceC2799aK2 interfaceC2799aK2 = this.T;
        String str = this.U;
        String tag = interfaceC2799aK2.getTag();
        synchronized (c1750Qv0.C) {
            c1750Qv0.C.put(new C9113xv0(tag, str), fArr);
        }
        try {
            InterfaceC0139Bi0 interfaceC0139Bi0 = c1750Qv0.E;
            if (interfaceC0139Bi0 != null) {
                interfaceC0139Bi0.k(new Long(Rg3.m(jNanoTime)));
            }
        } catch (Throwable unused) {
        }
        return fArr;
    }
}
