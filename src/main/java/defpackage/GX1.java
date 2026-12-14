package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GX1 implements InterfaceC7917tS1 {
    public InterfaceC3122bY1 O;
    public LX1 P;
    public String Q;
    public Object R;
    public Object[] S;
    public KX1 T;
    public final C4956iO1 U = new C4956iO1(this, 3);

    public GX1(InterfaceC3122bY1 interfaceC3122bY1, LX1 lx1, String str, Object obj, Object[] objArr) {
        this.O = interfaceC3122bY1;
        this.P = lx1;
        this.Q = str;
        this.R = obj;
        this.S = objArr;
    }

    public final void a() {
        String strB;
        LX1 lx1 = this.P;
        if (this.T != null) {
            throw new IllegalArgumentException(("entry(" + this.T + ") is not null").toString());
        }
        if (lx1 != null) {
            C4956iO1 c4956iO1 = this.U;
            Object objA = c4956iO1.a();
            if (objA == null || lx1.b(objA)) {
                this.T = lx1.a(this.Q, c4956iO1);
                return;
            }
            if (objA instanceof InterfaceC1276Mg2) {
                InterfaceC1276Mg2 interfaceC1276Mg2 = (InterfaceC1276Mg2) objA;
                if (interfaceC1276Mg2.b() == C8770wd3.X || interfaceC1276Mg2.b() == H53.Y || interfaceC1276Mg2.b() == C0675Gm0.b0) {
                    strB = "MutableState containing " + interfaceC1276Mg2.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strB = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strB = AbstractC6374ng3.b(objA);
            }
            throw new IllegalArgumentException(strB);
        }
    }

    @Override // defpackage.InterfaceC7917tS1
    public final void b() {
        a();
    }

    @Override // defpackage.InterfaceC7917tS1
    public final void c() {
        KX1 kx1 = this.T;
        if (kx1 != null) {
            ((C2231Vl1) kx1).B();
        }
    }

    @Override // defpackage.InterfaceC7917tS1
    public final void d() {
        KX1 kx1 = this.T;
        if (kx1 != null) {
            ((C2231Vl1) kx1).B();
        }
    }
}
