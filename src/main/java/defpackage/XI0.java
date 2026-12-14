package defpackage;

import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class XI0 implements InterfaceC2820aQ {
    public final HI0 O;
    public AbstractC8175uQ P;
    public InterfaceC5336jo2 Q;
    public int R;
    public int S;
    public int b0;
    public int c0;
    public final HashMap T = new HashMap();
    public final HashMap U = new HashMap();
    public final SI0 V = new SI0(this);
    public final QI0 W = new QI0(this);
    public final HashMap X = new HashMap();
    public final C5069io2 Y = new C5069io2();
    public final LinkedHashMap Z = new LinkedHashMap();
    public final C8266uk1 a0 = new C8266uk1(new Object[16]);
    public final String d0 = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    public XI0(HI0 hi0, InterfaceC5336jo2 interfaceC5336jo2) {
        this.O = hi0;
        this.Q = interfaceC5336jo2;
    }

    public static C8979xQ i(C8979xQ c8979xQ, HI0 hi0, boolean z, AbstractC8175uQ abstractC8175uQ, JN jn) {
        if (c8979xQ == null || c8979xQ.h0) {
            ViewGroup.LayoutParams layoutParams = OW2.a;
            c8979xQ = new C8979xQ(abstractC8175uQ, new C8406vG2(hi0));
        }
        if (z) {
            C7639sQ c7639sQ = c8979xQ.g0;
            c7639sQ.y = 100;
            c7639sQ.x = true;
            c8979xQ.l(jn);
            if (c7639sQ.E || c7639sQ.y != 100) {
                Se3.d("Cannot disable reuse from root if it was caused by other groups");
                throw null;
            }
            c7639sQ.y = -1;
            c7639sQ.x = false;
        } else {
            c8979xQ.l(jn);
        }
        return c8979xQ;
    }

    public final void a(int i) {
        boolean z;
        boolean z2 = false;
        this.b0 = 0;
        int size = (this.O.p().size() - this.c0) - 1;
        if (i <= size) {
            this.Y.clear();
            if (i <= size) {
                int i2 = i;
                while (true) {
                    this.Y.O.add(((PI0) this.T.get((HI0) this.O.p().get(i2))).a);
                    if (i2 == size) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.Q.g(this.Y);
            AbstractC0133Bg2 abstractC0133Bg2B = E03.b();
            InterfaceC0139Bi0 interfaceC0139Bi0F = abstractC0133Bg2B != null ? abstractC0133Bg2B.f() : null;
            AbstractC0133Bg2 abstractC0133Bg2C = E03.c(abstractC0133Bg2B);
            z = false;
            while (size >= i) {
                try {
                    HI0 hi0 = (HI0) this.O.p().get(size);
                    PI0 pi0 = (PI0) this.T.get(hi0);
                    Object obj = pi0.a;
                    if (this.Y.O.contains(obj)) {
                        this.b0++;
                        if (((Boolean) pi0.f.getValue()).booleanValue()) {
                            OI0 oi0 = hi0.l0;
                            oi0.r.Y = 3;
                            MI0 mi0 = oi0.s;
                            if (mi0 != null) {
                                mi0.W = 3;
                            }
                            pi0.f.setValue(Boolean.FALSE);
                            z = true;
                        }
                    } else {
                        HI0 hi1 = this.O;
                        hi1.Z = true;
                        this.T.remove(hi0);
                        C8979xQ c8979xQ = pi0.c;
                        if (c8979xQ != null) {
                            c8979xQ.a();
                        }
                        this.O.P(size, 1);
                        hi1.Z = false;
                    }
                    this.U.remove(obj);
                    size--;
                } catch (Throwable th) {
                    E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
                    throw th;
                }
            }
            E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
        } else {
            z = false;
        }
        if (z) {
            synchronized (AbstractC0757Hg2.b) {
                C5319jk1 c5319jk1 = ((C8273um0) AbstractC0757Hg2.i.get()).h;
                if (c5319jk1 != null && c5319jk1.h()) {
                    z2 = true;
                }
            }
            if (z2) {
                AbstractC0757Hg2.a();
            }
        }
        b();
    }

    public final void b() {
        int size = this.O.p().size();
        HashMap map = this.T;
        if (map.size() != size) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + map.size() + ") and the children count on the SubcomposeLayout (" + size + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if ((size - this.b0) - this.c0 < 0) {
            StringBuilder sbH = AbstractC6079mb1.h("Incorrect state. Total children ", size, ". Reusable children ");
            sbH.append(this.b0);
            sbH.append(". Precomposed children ");
            sbH.append(this.c0);
            throw new IllegalArgumentException(sbH.toString().toString());
        }
        HashMap map2 = this.X;
        if (map2.size() == this.c0) {
            return;
        }
        throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.c0 + ". Map size " + map2.size()).toString());
    }

    @Override // defpackage.InterfaceC2820aQ
    public final void c() {
        f(false);
    }

    @Override // defpackage.InterfaceC2820aQ
    public final void d() {
        HI0 hi0 = this.O;
        hi0.Z = true;
        HashMap map = this.T;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            C8979xQ c8979xQ = ((PI0) it.next()).c;
            if (c8979xQ != null) {
                c8979xQ.a();
            }
        }
        hi0.O();
        hi0.Z = false;
        map.clear();
        this.U.clear();
        this.c0 = 0;
        this.b0 = 0;
        this.X.clear();
        b();
    }

    @Override // defpackage.InterfaceC2820aQ
    public final void e() {
        f(true);
    }

    public final void f(boolean z) {
        this.c0 = 0;
        this.X.clear();
        HI0 hi0 = this.O;
        int size = hi0.p().size();
        if (this.b0 != size) {
            this.b0 = size;
            AbstractC0133Bg2 abstractC0133Bg2B = E03.b();
            InterfaceC0139Bi0 interfaceC0139Bi0F = abstractC0133Bg2B != null ? abstractC0133Bg2B.f() : null;
            AbstractC0133Bg2 abstractC0133Bg2C = E03.c(abstractC0133Bg2B);
            for (int i = 0; i < size; i++) {
                try {
                    HI0 hi1 = (HI0) hi0.p().get(i);
                    PI0 pi0 = (PI0) this.T.get(hi1);
                    if (pi0 != null && ((Boolean) pi0.f.getValue()).booleanValue()) {
                        OI0 oi0 = hi1.l0;
                        oi0.r.Y = 3;
                        MI0 mi0 = oi0.s;
                        if (mi0 != null) {
                            mi0.W = 3;
                        }
                        if (z) {
                            C8979xQ c8979xQ = pi0.c;
                            if (c8979xQ != null) {
                                c8979xQ.m();
                            }
                            pi0.f = T03.h(Boolean.FALSE, H53.Y);
                        } else {
                            pi0.f.setValue(Boolean.FALSE);
                        }
                        pi0.a = AbstractC3548d73.a;
                    }
                } catch (Throwable th) {
                    E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
                    throw th;
                }
            }
            E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
            this.U.clear();
        }
        b();
    }

    public final InterfaceC3998eo2 g(Object obj, InterfaceC0555Fi0 interfaceC0555Fi0) {
        HI0 hi0 = this.O;
        if (!hi0.E()) {
            return new VI0();
        }
        b();
        if (!this.U.containsKey(obj)) {
            this.Z.remove(obj);
            HashMap map = this.X;
            Object objJ = map.get(obj);
            if (objJ == null) {
                objJ = j(obj);
                if (objJ != null) {
                    int iIndexOf = hi0.p().indexOf(objJ);
                    int size = hi0.p().size();
                    hi0.Z = true;
                    hi0.I(iIndexOf, size, 1);
                    hi0.Z = false;
                    this.c0++;
                } else {
                    int size2 = hi0.p().size();
                    HI0 hi1 = new HI0(2, 0, true);
                    hi0.Z = true;
                    hi0.x(size2, hi1);
                    hi0.Z = false;
                    this.c0++;
                    objJ = hi1;
                }
                map.put(obj, objJ);
            }
            h((HI0) objJ, obj, interfaceC0555Fi0);
        }
        return new WI0(this, obj);
    }

    public final void h(HI0 hi0, Object obj, InterfaceC0555Fi0 interfaceC0555Fi0) {
        boolean z;
        HashMap map = this.T;
        Object obj2 = map.get(hi0);
        Object obj3 = obj2;
        if (obj2 == null) {
            JN jn = AP.a;
            PI0 pi0 = new PI0();
            pi0.a = obj;
            pi0.b = jn;
            pi0.c = null;
            pi0.f = T03.h(Boolean.TRUE, H53.Y);
            map.put(hi0, pi0);
            obj3 = pi0;
        }
        PI0 pi1 = (PI0) obj3;
        C8979xQ c8979xQ = pi1.c;
        if (c8979xQ != null) {
            synchronized (c8979xQ.R) {
                z = ((C4249fk1) c8979xQ.b0.P).e > 0;
            }
        } else {
            z = true;
        }
        if (pi1.b != interfaceC0555Fi0 || z || pi1.d) {
            pi1.b = interfaceC0555Fi0;
            AbstractC0133Bg2 abstractC0133Bg2B = E03.b();
            InterfaceC0139Bi0 interfaceC0139Bi0F = abstractC0133Bg2B != null ? abstractC0133Bg2B.f() : null;
            AbstractC0133Bg2 abstractC0133Bg2C = E03.c(abstractC0133Bg2B);
            try {
                HI0 hi1 = this.O;
                hi1.Z = true;
                InterfaceC0555Fi0 interfaceC0555Fi1 = pi1.b;
                C8979xQ c8979xQ2 = pi1.c;
                AbstractC8175uQ abstractC8175uQ = this.P;
                if (abstractC8175uQ == null) {
                    throw new IllegalStateException("parent composition reference not set".toString());
                }
                pi1.c = i(c8979xQ2, hi0, pi1.e, abstractC8175uQ, new JN(new S8(13, pi1, interfaceC0555Fi1), true, -1750409193));
                pi1.e = false;
                hi1.Z = false;
                E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
                pi1.d = false;
            } catch (Throwable th) {
                E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
                throw th;
            }
        }
    }

    public final HI0 j(Object obj) {
        HashMap map;
        int i;
        if (this.b0 == 0) {
            return null;
        }
        HI0 hi0 = this.O;
        int size = hi0.p().size() - this.c0;
        int i2 = size - this.b0;
        int i3 = size - 1;
        int i4 = i3;
        while (true) {
            map = this.T;
            if (i4 < i2) {
                i = -1;
                break;
            }
            if (AbstractC2894ag3.b(((PI0) map.get((HI0) hi0.p().get(i4))).a, obj)) {
                i = i4;
                break;
            }
            i4--;
        }
        if (i == -1) {
            while (true) {
                if (i3 < i2) {
                    i4 = i3;
                    break;
                }
                PI0 pi0 = (PI0) map.get((HI0) hi0.p().get(i3));
                Object obj2 = pi0.a;
                if (obj2 == AbstractC3548d73.a || this.Q.p(obj, obj2)) {
                    pi0.a = obj;
                    i4 = i3;
                    i = i4;
                    break;
                }
                i3--;
            }
        }
        if (i == -1) {
            return null;
        }
        if (i4 != i2) {
            hi0.Z = true;
            hi0.I(i4, i2, 1);
            hi0.Z = false;
        }
        this.b0--;
        HI0 hi1 = (HI0) hi0.p().get(i2);
        PI0 pi1 = (PI0) map.get(hi1);
        pi1.f = T03.h(Boolean.TRUE, H53.Y);
        pi1.e = true;
        pi1.d = true;
        return hi1;
    }
}
