package defpackage;

import androidx.compose.foundation.lazy.layout.a;
import java.util.List;

/* JADX INFO: renamed from: yK0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9224yK0 implements InterfaceC6462o12 {
    public static final YJ1 x = Ih3.g(C7884tK0.Q, C7872tH0.b0);
    public boolean b;
    public C7348rK0 c;
    public final C8148uJ0 d;
    public float h;
    public HI0 k;
    public final C3332cK0 p;
    public final C9126xy1 t;
    public final C9126xy1 u;
    public final InterfaceC6123mk1 v;
    public C9570zd w;
    public final C8471vX a = new C8471vX(2, 1);
    public final C6666om0 e = new C6666om0(this, 28);
    public final C9126xy1 f = T03.h(AbstractC9492zK0.b, C8770wd3.X);
    public final C1703Qj1 g = new C1703Qj1();
    public final GX i = new GX(new C2650Zm0(this, 16));
    public final boolean j = true;
    public final AJ0 l = new AJ0(this, 1);
    public final C0990Jn m = new C0990Jn();
    public final a n = new a();
    public final RF0 o = new RF0(1);
    public final LS1 q = new LS1(this);
    public final ZJ0 r = new ZJ0();
    public final InterfaceC6123mk1 s = K73.c();

    public C9224yK0(int i, int i2) {
        this.d = new C8148uJ0(i, i2, 1);
        this.p = new C3332cK0(new C3811e7(this, i, 5));
        Boolean bool = Boolean.FALSE;
        H53 h53 = H53.Y;
        this.t = T03.h(bool, h53);
        this.u = T03.h(bool, h53);
        this.v = K73.c();
        this.w = new C9570zd(VJ2.a, Float.valueOf(0.0f), new C0014Ad(0.0f), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static Object f(C9224yK0 c9224yK0, int i, InterfaceC4174fU interfaceC4174fU) {
        GY gy = ((C7348rK0) c9224yK0.f.getValue()).h;
        float f = AbstractC3863eJ0.a;
        C6666om0 c6666om0 = c9224yK0.e;
        Object objC = ((C9224yK0) c6666om0.P).c(EnumC8802wk1.O, new C3596dJ0(i, gy, c6666om0, 0, null), interfaceC4174fU);
        XU xu = XU.O;
        UG2 ug2 = UG2.a;
        if (objC != xu) {
            objC = ug2;
        }
        if (objC != xu) {
            objC = ug2;
        }
        return objC == xu ? objC : ug2;
    }

    @Override // defpackage.InterfaceC6462o12
    public final boolean a() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    @Override // defpackage.InterfaceC6462o12
    public final boolean b() {
        return this.i.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC6462o12
    public final Object c(EnumC8802wk1 enumC8802wk1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        C8152uK0 c8152uK0;
        C9224yK0 c9224yK0;
        if (interfaceC4174fU instanceof C8152uK0) {
            c8152uK0 = (C8152uK0) interfaceC4174fU;
            int i = c8152uK0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8152uK0.W = i - Integer.MIN_VALUE;
            } else {
                c8152uK0 = new C8152uK0(this, interfaceC4174fU);
            }
        } else {
            c8152uK0 = new C8152uK0(this, interfaceC4174fU);
        }
        Object obj = c8152uK0.U;
        XU xu = XU.O;
        int i2 = c8152uK0.W;
        if (i2 != 0) {
            if (i2 == 1) {
                interfaceC0555Fi0 = c8152uK0.T;
                enumC8802wk1 = c8152uK0.S;
                c9224yK0 = c8152uK0.R;
                Gg3.i(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return UG2.a;
        }
        Gg3.i(obj);
        c8152uK0.R = this;
        c8152uK0.S = enumC8802wk1;
        c8152uK0.T = interfaceC0555Fi0;
        c8152uK0.W = 1;
        if (this.m.m(c8152uK0) == xu) {
            return xu;
        }
        c9224yK0 = this;
        GX gx = c9224yK0.i;
        c8152uK0.R = null;
        c8152uK0.S = null;
        c8152uK0.T = null;
        c8152uK0.W = 2;
        if (gx.c(enumC8802wk1, interfaceC0555Fi0, c8152uK0) == xu) {
            return xu;
        }
        return UG2.a;
    }

    @Override // defpackage.InterfaceC6462o12
    public final boolean d() {
        return ((Boolean) this.t.getValue()).booleanValue();
    }

    @Override // defpackage.InterfaceC6462o12
    public final float e(float f) {
        return this.i.e(f);
    }

    public final void g(C7348rK0 c7348rK0, boolean z, boolean z2) {
        if (!z && this.b) {
            this.c = c7348rK0;
            return;
        }
        if (z) {
            this.b = true;
        }
        C7616sK0 c7616sK0 = c7348rK0.a;
        this.u.setValue(Boolean.valueOf(((c7616sK0 != null ? c7616sK0.a : 0) == 0 && c7348rK0.b == 0) ? false : true));
        this.t.setValue(Boolean.valueOf(c7348rK0.c));
        this.h -= c7348rK0.d;
        this.f.setValue(c7348rK0);
        C8148uJ0 c8148uJ0 = this.d;
        if (z2) {
            int i = c7348rK0.b;
            if (i < 0.0f) {
                c8148uJ0.getClass();
                throw new IllegalStateException(("scrollOffset should be non-negative (" + i + ')').toString());
            }
            c8148uJ0.c.i(i);
        } else {
            c8148uJ0.getClass();
            c8148uJ0.e = c7616sK0 != null ? c7616sK0.j : null;
            if (c8148uJ0.d || c7348rK0.m > 0) {
                c8148uJ0.d = true;
                int i2 = c7348rK0.b;
                if (i2 < 0.0f) {
                    throw new IllegalStateException(("scrollOffset should be non-negative (" + i2 + ')').toString());
                }
                c8148uJ0.c(c7616sK0 != null ? c7616sK0.a : 0, i2);
            }
            if (this.j) {
                C8471vX c8471vX = this.a;
                if (c8471vX.b != -1) {
                    List list = c7348rK0.j;
                    if (!list.isEmpty()) {
                        if (c8471vX.b != (c8471vX.c ? ((C7616sK0) AbstractC6552oM.R(list)).a + 1 : ((C7616sK0) AbstractC6552oM.I(list)).a - 1)) {
                            c8471vX.b = -1;
                            InterfaceC3065bK0 interfaceC3065bK0 = (InterfaceC3065bK0) c8471vX.d;
                            if (interfaceC3065bK0 != null) {
                                interfaceC3065bK0.cancel();
                            }
                            c8471vX.d = null;
                        }
                    }
                }
            }
        }
        if (z) {
            float fC = c7348rK0.h.C(AbstractC9492zK0.a);
            float f = c7348rK0.e;
            if (f <= fC) {
                return;
            }
            AbstractC0133Bg2 abstractC0133Bg2B = E03.b();
            InterfaceC0139Bi0 interfaceC0139Bi0F = abstractC0133Bg2B != null ? abstractC0133Bg2B.f() : null;
            AbstractC0133Bg2 abstractC0133Bg2C = E03.c(abstractC0133Bg2B);
            try {
                float fFloatValue = ((Number) this.w.P.getValue()).floatValue();
                C9570zd c9570zd = this.w;
                boolean z3 = c9570zd.T;
                WU wu = c7348rK0.g;
                if (z3) {
                    this.w = Ka3.b(c9570zd, fFloatValue - f);
                    AbstractC5030if3.f(wu, null, 0, new C8688wK0(this, null), 3);
                } else {
                    this.w = new C9570zd(VJ2.a, Float.valueOf(-f), null, 60);
                    AbstractC5030if3.f(wu, null, 0, new C8956xK0(this, null), 3);
                }
            } finally {
                E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
            }
        }
    }

    public final C7348rK0 h() {
        return (C7348rK0) this.f.getValue();
    }

    public final void i(float f, C7348rK0 c7348rK0) {
        InterfaceC3065bK0 interfaceC3065bK0;
        InterfaceC3065bK0 interfaceC3065bK1;
        Object obj;
        InterfaceC3065bK0 interfaceC3065bK2;
        if (this.j) {
            C8471vX c8471vX = this.a;
            c8471vX.getClass();
            if (!c7348rK0.j.isEmpty()) {
                boolean z = f < 0.0f;
                List list = c7348rK0.j;
                int i = z ? ((C7616sK0) AbstractC6552oM.R(list)).a + 1 : ((C7616sK0) AbstractC6552oM.I(list)).a - 1;
                if (i < 0 || i >= c7348rK0.m) {
                    return;
                }
                if (i != c8471vX.b) {
                    if (c8471vX.c != z && (interfaceC3065bK2 = (InterfaceC3065bK0) c8471vX.d) != null) {
                        interfaceC3065bK2.cancel();
                    }
                    c8471vX.c = z;
                    c8471vX.b = i;
                    C9224yK0 c9224yK0 = (C9224yK0) this.q.O;
                    AbstractC0133Bg2 abstractC0133Bg2B = E03.b();
                    InterfaceC0139Bi0 interfaceC0139Bi0F = abstractC0133Bg2B != null ? abstractC0133Bg2B.f() : null;
                    AbstractC0133Bg2 abstractC0133Bg2C = E03.c(abstractC0133Bg2B);
                    try {
                        long j = ((C7348rK0) c9224yK0.f.getValue()).i;
                        E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
                        C3332cK0 c3332cK0 = c9224yK0.p;
                        C2231Vl1 c2231Vl1 = c3332cK0.c;
                        if (c2231Vl1 != null) {
                            C6010mK1 c6010mK1 = new C6010mK1(c2231Vl1, i, j, c3332cK0.b);
                            ((InterfaceC6546oK1) c2231Vl1.R).a(c6010mK1);
                            obj = c6010mK1;
                        } else {
                            obj = R30.a;
                        }
                        c8471vX.d = obj;
                    } catch (Throwable th) {
                        E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
                        throw th;
                    }
                }
                if (!z) {
                    if (c7348rK0.k - ((C7616sK0) AbstractC6552oM.I(list)).m >= f || (interfaceC3065bK0 = (InterfaceC3065bK0) c8471vX.d) == null) {
                        return;
                    }
                    interfaceC3065bK0.a();
                    return;
                }
                C7616sK0 c7616sK0 = (C7616sK0) AbstractC6552oM.R(list);
                if (((c7616sK0.m + c7616sK0.n) + c7348rK0.p) - c7348rK0.l >= (-f) || (interfaceC3065bK1 = (InterfaceC3065bK0) c8471vX.d) == null) {
                    return;
                }
                interfaceC3065bK1.a();
            }
        }
    }

    public final Object j(int i, int i2, InterfaceC4174fU interfaceC4174fU) {
        Object objC = c(EnumC8802wk1.O, new C8420vK0(this, i, i2, null), interfaceC4174fU);
        return objC == XU.O ? objC : UG2.a;
    }

    public final void k(int i, int i2) {
        C8148uJ0 c8148uJ0 = this.d;
        if (c8148uJ0.b.h() != i || c8148uJ0.c.h() != i2) {
            this.n.e();
        }
        c8148uJ0.c(i, i2);
        c8148uJ0.e = null;
        HI0 hi0 = this.k;
        if (hi0 != null) {
            hi0.k();
        }
    }
}
