package defpackage;

/* JADX INFO: renamed from: fQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4158fQ extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public boolean S;
    public int T;
    public /* synthetic */ float U;
    public final /* synthetic */ ScrollCaptureCallbackC4426gQ V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4158fQ(ScrollCaptureCallbackC4426gQ scrollCaptureCallbackC4426gQ, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = scrollCaptureCallbackC4426gQ;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4158fQ) r((InterfaceC4174fU) obj2, Float.valueOf(((Number) obj).floatValue()))).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4158fQ c4158fQ = new C4158fQ(this.V, interfaceC4174fU);
        c4158fQ.U = ((Number) obj).floatValue();
        return c4158fQ;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            float f = this.U;
            ScrollCaptureCallbackC4426gQ scrollCaptureCallbackC4426gQ = this.V;
            C6477o42 c6477o42 = scrollCaptureCallbackC4426gQ.a;
            InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) Mh3.c(c6477o42.d, AbstractC4871i42.e);
            if (interfaceC0555Fi0 == null) {
                Cf3.e("Required value was null.");
                throw null;
            }
            boolean z2 = ((K02) scrollCaptureCallbackC4426gQ.a.d.e(C7548s42.p)).c;
            if (z2) {
                f = -f;
            }
            C1935Sp1 c1935Sp1 = new C1935Sp1(R73.a(0.0f, f));
            this.S = z2;
            this.T = 1;
            obj = interfaceC0555Fi0.j(c1935Sp1, this);
            if (obj == xu) {
                return xu;
            }
            z = z2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = this.S;
            Gg3.i(obj);
        }
        float f2 = C1935Sp1.f(((C1935Sp1) obj).a);
        if (z) {
            f2 = -f2;
        }
        return new Float(f2);
    }
}
