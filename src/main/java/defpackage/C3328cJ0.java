package defpackage;

/* JADX INFO: renamed from: cJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3328cJ0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ C6666om0 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ C4964iQ1 S;
    public final /* synthetic */ T02 T;
    public final /* synthetic */ C4696hQ1 U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ float W;
    public final /* synthetic */ C5230jQ1 X;
    public final /* synthetic */ int Y = 100;
    public final /* synthetic */ int Z;
    public final /* synthetic */ C5766lQ1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3328cJ0(C6666om0 c6666om0, int i, float f, C4964iQ1 c4964iQ1, T02 t02, C4696hQ1 c4696hQ1, boolean z, float f2, C5230jQ1 c5230jQ1, int i2, C5766lQ1 c5766lQ1) {
        super(1);
        this.P = c6666om0;
        this.Q = i;
        this.R = f;
        this.S = c4964iQ1;
        this.T = t02;
        this.U = c4696hQ1;
        this.V = z;
        this.W = f2;
        this.X = c5230jQ1;
        this.Z = i2;
        this.a0 = c5766lQ1;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ee  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C9034xd c9034xd = (C9034xd) obj;
        C6666om0 c6666om0 = this.P;
        int i = this.Q;
        boolean zA = AbstractC3863eJ0.a(c6666om0, i);
        C4696hQ1 c4696hQ1 = this.U;
        int i2 = this.Z;
        boolean z = this.V;
        if (!zA) {
            float f = this.R;
            float fE = f > 0.0f ? AbstractC9316yf3.e(((Number) c9034xd.e.getValue()).floatValue(), f) : AbstractC9316yf3.b(((Number) c9034xd.e.getValue()).floatValue(), f);
            C4964iQ1 c4964iQ1 = this.S;
            float f2 = fE - c4964iQ1.O;
            float fA = this.T.a(f2);
            if (AbstractC3863eJ0.a(c6666om0, i) || C3596dJ0.x(z, c6666om0, i, i2)) {
                if (C3596dJ0.x(z, c6666om0, i, i2)) {
                    ((C9224yK0) c6666om0.P).k(i, i2);
                    c4696hQ1.O = false;
                    c9034xd.a();
                } else if (AbstractC3863eJ0.a(c6666om0, i)) {
                    throw new LD0(AbstractC7404rY0.l(c6666om0.D(i)), (C9570zd) this.a0.O);
                }
            } else if (f2 == fA) {
                c4964iQ1.O += f2;
                float f3 = this.W;
                if (z) {
                    if (((Number) c9034xd.e.getValue()).floatValue() > f3) {
                        c9034xd.a();
                    }
                } else if (((Number) c9034xd.e.getValue()).floatValue() < (-f3)) {
                    c9034xd.a();
                }
                int i3 = this.Y;
                C5230jQ1 c5230jQ1 = this.X;
                if (z) {
                    if (c5230jQ1.O >= 2) {
                        C7616sK0 c7616sK0 = (C7616sK0) AbstractC6552oM.S(((C9224yK0) c6666om0.P).h().j);
                        if (i - (c7616sK0 != null ? c7616sK0.a : 0) > i3) {
                            ((C9224yK0) c6666om0.P).k(i - i3, 0);
                        }
                    }
                } else if (c5230jQ1.O >= 2 && c6666om0.E() - i > i3) {
                    ((C9224yK0) c6666om0.P).k(i3 + i, 0);
                }
                if (C3596dJ0.x(z, c6666om0, i, i2)) {
                    ((C9224yK0) c6666om0.P).k(i, i2);
                    c4696hQ1.O = false;
                    c9034xd.a();
                } else if (AbstractC3863eJ0.a(c6666om0, i)) {
                    throw new LD0(AbstractC7404rY0.l(c6666om0.D(i)), (C9570zd) this.a0.O);
                }
            } else {
                c9034xd.a();
                c4696hQ1.O = false;
            }
        } else if (C3596dJ0.x(z, c6666om0, i, i2)) {
            ((C9224yK0) c6666om0.P).k(i, i2);
            c4696hQ1.O = false;
            c9034xd.a();
        } else if (AbstractC3863eJ0.a(c6666om0, i)) {
            throw new LD0(AbstractC7404rY0.l(c6666om0.D(i)), (C9570zd) this.a0.O);
        }
        return UG2.a;
    }
}
