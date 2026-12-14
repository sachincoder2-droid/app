package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.security.crypto.MasterKey;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Po, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1617Po extends AbstractC2902ai1 implements BI0, InterfaceC2722a30, InterfaceC5941m42, CJ1, InterfaceC3972ei1, InterfaceC4508gi1, InterfaceC9662zy1, InterfaceC7340rI0, InterfaceC7202qm0, InterfaceC6634of0, InterfaceC0127Bf0, InterfaceC0439Ef0, InterfaceC2483Xw1, InterfaceC2949au {
    public InterfaceC2631Zh1 b0;
    public C1409No c0;
    public HashSet d0;

    @Override // defpackage.InterfaceC2483Xw1
    public final boolean D() {
        return this.a0;
    }

    @Override // defpackage.AbstractC2902ai1
    public final void I0() {
        Q0(true);
    }

    @Override // defpackage.InterfaceC9662zy1
    public final Object J(GY gy, Object obj) {
        return ((InterfaceC9394yy1) this.b0).j();
    }

    @Override // defpackage.AbstractC2902ai1
    public final void J0() {
        R0();
    }

    @Override // defpackage.CJ1
    public final void L(C7613sJ1 c7613sJ1, EnumC7881tJ1 enumC7881tJ1, long j) {
        boolean z;
        C0991Jn0 c0991Jn0 = ((DJ1) this.b0).e;
        c0991Jn0.getClass();
        List list = c7613sJ1.a;
        DJ1 dj1 = (DJ1) c0991Jn0.R;
        if (dj1.d) {
            z = true;
            break;
        }
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            }
            C9489zJ1 c9489zJ1 = (C9489zJ1) list.get(i);
            if (AbstractC7158qc3.c(c9489zJ1) || AbstractC7158qc3.e(c9489zJ1)) {
                z = true;
                break;
            }
            i++;
        }
        int i2 = c0991Jn0.P;
        EnumC7881tJ1 enumC7881tJ2 = EnumC7881tJ1.Q;
        if (i2 != 3) {
            if (enumC7881tJ1 == EnumC7881tJ1.O && z) {
                c0991Jn0.h(c7613sJ1);
            }
            if (enumC7881tJ1 == enumC7881tJ2 && !z) {
                c0991Jn0.h(c7613sJ1);
            }
        }
        if (enumC7881tJ1 == enumC7881tJ2) {
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                if (!AbstractC7158qc3.e((C9489zJ1) list.get(i3))) {
                    return;
                }
            }
            c0991Jn0.P = 1;
            dj1.d = false;
        }
    }

    @Override // defpackage.InterfaceC5941m42
    public final void P(C5137j42 c5137j42) {
        C5137j42 c5137j42L = ((InterfaceC5405k42) this.b0).l();
        if (c5137j42L.P) {
            c5137j42.P = true;
        }
        if (c5137j42L.Q) {
            c5137j42.Q = true;
        }
        for (Map.Entry entry : c5137j42L.O.entrySet()) {
            C8352v42 c8352v42 = (C8352v42) entry.getKey();
            Object value = entry.getValue();
            LinkedHashMap linkedHashMap = c5137j42.O;
            if (!linkedHashMap.containsKey(c8352v42)) {
                linkedHashMap.put(c8352v42, value);
            } else if (value instanceof I0) {
                I0 i0 = (I0) linkedHashMap.get(c8352v42);
                String str = i0.a;
                if (str == null) {
                    str = ((I0) value).a;
                }
                InterfaceC0347Di0 interfaceC0347Di0 = i0.b;
                if (interfaceC0347Di0 == null) {
                    interfaceC0347Di0 = ((I0) value).b;
                }
                linkedHashMap.put(c8352v42, new I0(str, interfaceC0347Di0));
            }
        }
    }

    public final void Q0(boolean z) {
        if (!this.a0) {
            Cf3.d("initializeModifier called on unattached node");
            throw null;
        }
        InterfaceC2631Zh1 interfaceC2631Zh1 = this.b0;
        if ((this.Q & 32) != 0) {
            if (interfaceC2631Zh1 instanceof InterfaceC3437ci1) {
                C1513Oo c1513Oo = new C1513Oo(this, 0);
                C8266uk1 c8266uk1 = ((C6608oa) S03.i(this)).e1;
                if (!c8266uk1.i(c1513Oo)) {
                    c8266uk1.c(c1513Oo);
                }
            }
            if (interfaceC2631Zh1 instanceof InterfaceC4240fi1) {
                InterfaceC4240fi1 interfaceC4240fi1 = (InterfaceC4240fi1) interfaceC2631Zh1;
                C1409No c1409No = this.c0;
                if (c1409No == null || !c1409No.a(interfaceC4240fi1.getKey())) {
                    C1409No c1409No2 = new C1409No();
                    c1409No2.b = interfaceC4240fi1;
                    this.c0 = c1409No2;
                    if (((C2568Yr2) S03.h(this).k0.e).b0) {
                        C3705di1 modifierLocalManager = ((C6608oa) S03.i(this)).getModifierLocalManager();
                        HM1 key = interfaceC4240fi1.getKey();
                        modifierLocalManager.b.c(this);
                        modifierLocalManager.c.c(key);
                        modifierLocalManager.a();
                    }
                } else {
                    c1409No.b = interfaceC4240fi1;
                    C3705di1 modifierLocalManager2 = ((C6608oa) S03.i(this)).getModifierLocalManager();
                    HM1 key2 = interfaceC4240fi1.getKey();
                    modifierLocalManager2.b.c(this);
                    modifierLocalManager2.c.c(key2);
                    modifierLocalManager2.a();
                }
            }
        }
        if ((this.Q & 4) != 0 && !z) {
            S03.f(this, 2).f1();
        }
        if ((this.Q & 2) != 0) {
            if (((C2568Yr2) S03.h(this).k0.e).b0) {
                AbstractC0472En1 abstractC0472En1 = this.V;
                ((DI0) abstractC0472En1).x1(this);
                InterfaceC1339Mw1 interfaceC1339Mw1 = abstractC0472En1.s0;
                if (interfaceC1339Mw1 != null) {
                    interfaceC1339Mw1.invalidate();
                }
            }
            if (!z) {
                S03.f(this, 2).f1();
                S03.h(this).A();
            }
        }
        if (interfaceC2631Zh1 instanceof AJ0) {
            ((AJ0) interfaceC2631Zh1).m(S03.h(this));
        }
        if ((this.Q & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 && (interfaceC2631Zh1 instanceof C0990Jn) && ((C2568Yr2) S03.h(this).k0.e).b0) {
            S03.h(this).A();
        }
        int i = this.Q;
        if ((i & 16) != 0 && (interfaceC2631Zh1 instanceof DJ1)) {
            ((DJ1) interfaceC2631Zh1).e.Q = this.V;
        }
        if ((i & 8) != 0) {
            ((C6608oa) S03.i(this)).y();
        }
    }

    public final void R0() {
        if (!this.a0) {
            Cf3.d("unInitializeModifier called on unattached node");
            throw null;
        }
        InterfaceC2631Zh1 interfaceC2631Zh1 = this.b0;
        if ((this.Q & 32) != 0) {
            if (interfaceC2631Zh1 instanceof InterfaceC4240fi1) {
                C3705di1 modifierLocalManager = ((C6608oa) S03.i(this)).getModifierLocalManager();
                HM1 key = ((InterfaceC4240fi1) interfaceC2631Zh1).getKey();
                modifierLocalManager.d.c(S03.h(this));
                modifierLocalManager.e.c(key);
                modifierLocalManager.a();
            }
            if (interfaceC2631Zh1 instanceof InterfaceC3437ci1) {
                ((InterfaceC3437ci1) interfaceC2631Zh1).f(AbstractC9532zU0.b);
            }
        }
        if ((this.Q & 8) != 0) {
            ((C6608oa) S03.i(this)).y();
        }
    }

    public final void S0() {
        if (this.a0) {
            this.d0.clear();
            ((C6608oa) S03.i(this)).getSnapshotObserver().a(this, C9616zn.R, new C1513Oo(this, 1));
        }
    }

    @Override // defpackage.InterfaceC0127Bf0
    public final void X(InterfaceC9313yf0 interfaceC9313yf0) {
        Cf3.d("applyFocusProperties called on wrong node");
        throw null;
    }

    @Override // defpackage.InterfaceC6634of0
    public final void Z(EnumC0647Gf0 enumC0647Gf0) {
        Cf3.d("onFocusEvent called on wrong node");
        throw null;
    }

    @Override // defpackage.InterfaceC2949au
    public final GY a() {
        return S03.h(this).f0;
    }

    @Override // defpackage.BI0
    public final int b(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return ((InterfaceC9484zI0) this.b0).b(jc0, interfaceC2299Wc1, i);
    }

    @Override // defpackage.BI0
    public final int c(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return ((InterfaceC9484zI0) this.b0).c(jc0, interfaceC2299Wc1, i);
    }

    @Override // defpackage.CJ1
    public final boolean c0() {
        ((DJ1) this.b0).e.getClass();
        return true;
    }

    @Override // defpackage.InterfaceC2949au
    public final long d() {
        return Mf3.d(S03.f(this, 128).Q);
    }

    @Override // defpackage.InterfaceC2722a30
    public final void e(JI0 ji0) {
        ((Z20) this.b0).e(ji0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [ai1] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [ai1] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // defpackage.InterfaceC3972ei1, defpackage.InterfaceC4508gi1
    public final Object f(HM1 hm1) {
        C8711wQ c8711wQ;
        this.d0.add(hm1);
        AbstractC2902ai1 abstractC2902ai1 = this.O;
        if (!abstractC2902ai1.a0) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.S;
        HI0 hi0H = S03.h(this);
        while (hi0H != null) {
            if ((((AbstractC2902ai1) hi0H.k0.f).R & 32) != 0) {
                while (abstractC2902ai2 != null) {
                    if ((abstractC2902ai2.Q & 32) != 0) {
                        ?? B = abstractC2902ai2;
                        ?? c8266uk1 = 0;
                        while (B != 0) {
                            if (B instanceof InterfaceC3972ei1) {
                                InterfaceC3972ei1 interfaceC3972ei1 = (InterfaceC3972ei1) B;
                                if (interfaceC3972ei1.l().a(hm1)) {
                                    return interfaceC3972ei1.l().b(hm1);
                                }
                            } else if ((B.Q & 32) != 0 && (B instanceof AbstractC5260jY)) {
                                AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) B).c0;
                                int i = 0;
                                B = B;
                                c8266uk1 = c8266uk1;
                                while (abstractC2902ai3 != null) {
                                    if ((abstractC2902ai3.Q & 32) != 0) {
                                        i++;
                                        c8266uk1 = c8266uk1;
                                        if (i == 1) {
                                            B = abstractC2902ai3;
                                        } else {
                                            if (c8266uk1 == 0) {
                                                c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                            }
                                            if (B != 0) {
                                                c8266uk1.c(B);
                                                B = 0;
                                            }
                                            c8266uk1.c(abstractC2902ai3);
                                        }
                                    }
                                    abstractC2902ai3 = abstractC2902ai3.T;
                                    B = B;
                                    c8266uk1 = c8266uk1;
                                }
                                if (i == 1) {
                                }
                            }
                            B = S03.b(c8266uk1);
                        }
                    }
                    abstractC2902ai2 = abstractC2902ai2.S;
                }
            }
            hi0H = hi0H.s();
            abstractC2902ai2 = (hi0H == null || (c8711wQ = hi0H.k0) == null) ? null : (C2568Yr2) c8711wQ.e;
        }
        return hm1.a.a();
    }

    @Override // defpackage.BI0
    public final int g(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return ((InterfaceC9484zI0) this.b0).g(jc0, interfaceC2299Wc1, i);
    }

    @Override // defpackage.InterfaceC2949au
    public final EnumC8144uI0 getLayoutDirection() {
        return S03.h(this).g0;
    }

    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        return ((InterfaceC9484zI0) this.b0).h(interfaceC3145bd1, interfaceC2299Wc1, j);
    }

    @Override // defpackage.BI0
    public final int i(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return ((InterfaceC9484zI0) this.b0).i(jc0, interfaceC2299Wc1, i);
    }

    @Override // defpackage.InterfaceC3972ei1
    public final V53 l() {
        C1409No c1409No = this.c0;
        return c1409No != null ? c1409No : S50.b;
    }

    @Override // defpackage.CJ1
    public final void m0() {
        C0991Jn0 c0991Jn0 = ((DJ1) this.b0).e;
        if (c0991Jn0.P == 2) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setSource(0);
            DJ1 dj1 = (DJ1) c0991Jn0.R;
            InterfaceC0139Bi0 interfaceC0139Bi0 = dj1.b;
            if (interfaceC0139Bi0 == null) {
                interfaceC0139Bi0 = null;
            }
            interfaceC0139Bi0.k(motionEventObtain);
            motionEventObtain.recycle();
            c0991Jn0.P = 1;
            dj1.d = false;
        }
    }

    @Override // defpackage.InterfaceC7340rI0
    public final void r(InterfaceC7876tI0 interfaceC7876tI0) {
    }

    @Override // defpackage.InterfaceC7340rI0
    public final void t(long j) {
    }

    @Override // defpackage.InterfaceC2722a30
    public final void t0() {
        B53.a(this);
    }

    public final String toString() {
        return this.b0.toString();
    }

    @Override // defpackage.InterfaceC7202qm0
    public final void v(AbstractC0472En1 abstractC0472En1) {
        C0990Jn c0990Jn = (C0990Jn) this.b0;
        if (c0990Jn.b) {
            return;
        }
        c0990Jn.b = true;
        C9277yX1 c9277yX1 = c0990Jn.c;
        if (c9277yX1 != null) {
            c9277yX1.l(UG2.a);
        }
        c0990Jn.c = null;
    }

    @Override // defpackage.CJ1
    public final void x0() {
        ((DJ1) this.b0).e.getClass();
    }
}
