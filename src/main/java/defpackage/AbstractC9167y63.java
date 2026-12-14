package defpackage;

import android.graphics.Rect;
import android.graphics.Region;
import android.text.InputFilter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: y63, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9167y63 {
    public static final C6298nP1 a = new C6298nP1(0.0f, 0.0f, 10.0f, 10.0f);

    public static final C1495Oj1 a(C7280r42 c7280r42) {
        C6477o42 c6477o42A = c7280r42.a();
        C1495Oj1 c1495Oj1A = VB0.a();
        HI0 hi0 = c6477o42A.c;
        if (hi0.F() && hi0.E()) {
            C6298nP1 c6298nP1E = c6477o42A.e();
            b(new Region(Math.round(c6298nP1E.a), Math.round(c6298nP1E.b), Math.round(c6298nP1E.c), Math.round(c6298nP1E.d)), c6477o42A, c1495Oj1A, c6477o42A, new Region());
        }
        return c1495Oj1A;
    }

    public static final void b(Region region, C6477o42 c6477o42, C1495Oj1 c1495Oj1, C6477o42 c6477o43, Region region2) {
        HI0 hi0;
        InterfaceC4458gY interfaceC4458gYF;
        boolean zF = c6477o43.c.F();
        HI0 hi1 = c6477o43.c;
        boolean z = (zF && hi1.E()) ? false : true;
        boolean zIsEmpty = region.isEmpty();
        int i = c6477o42.g;
        int i2 = c6477o43.g;
        if (!zIsEmpty || i2 == i) {
            if (!z || c6477o43.e) {
                C5137j42 c5137j42 = c6477o43.d;
                boolean z2 = c5137j42.P;
                InterfaceC4458gY interfaceC4458gY = c6477o43.a;
                if (z2 && (interfaceC4458gYF = Nh3.f(hi1)) != null) {
                    interfaceC4458gY = interfaceC4458gYF;
                }
                AbstractC2902ai1 abstractC2902ai1 = ((AbstractC2902ai1) interfaceC4458gY).O;
                Object obj = c5137j42.O.get(AbstractC4871i42.b);
                if (obj == null) {
                    obj = null;
                }
                boolean z3 = obj != null;
                boolean z4 = abstractC2902ai1.O.a0;
                C6298nP1 c6298nP1 = C6298nP1.e;
                if (z4) {
                    if (z3) {
                        AbstractC0472En1 abstractC0472En1F = S03.f(abstractC2902ai1, 8);
                        if (abstractC0472En1F.Z0().a0) {
                            InterfaceC7876tI0 interfaceC7876tI0F = Sg3.f(abstractC0472En1F);
                            C3981ek1 c3981ek1 = abstractC0472En1F.n0;
                            if (c3981ek1 == null) {
                                c3981ek1 = new C3981ek1();
                                c3981ek1.b = 0.0f;
                                c3981ek1.c = 0.0f;
                                c3981ek1.d = 0.0f;
                                c3981ek1.e = 0.0f;
                                abstractC0472En1F.n0 = c3981ek1;
                            }
                            long jP0 = abstractC0472En1F.P0(abstractC0472En1F.Y0());
                            c3981ek1.b = -C2088Ub2.d(jP0);
                            c3981ek1.c = -C2088Ub2.b(jP0);
                            c3981ek1.d = C2088Ub2.d(jP0) + abstractC0472En1F.m0();
                            c3981ek1.e = C2088Ub2.b(jP0) + abstractC0472En1F.k0();
                            while (true) {
                                if (abstractC0472En1F == interfaceC7876tI0F) {
                                    c6298nP1 = new C6298nP1(c3981ek1.b, c3981ek1.c, c3981ek1.d, c3981ek1.e);
                                    break;
                                }
                                abstractC0472En1F.o1(c3981ek1, false, true);
                                if (c3981ek1.f()) {
                                    break;
                                } else {
                                    abstractC0472En1F = abstractC0472En1F.c0;
                                }
                            }
                        }
                    } else {
                        AbstractC0472En1 abstractC0472En1F2 = S03.f(abstractC2902ai1, 8);
                        c6298nP1 = Sg3.f(abstractC0472En1F2).P(abstractC0472En1F2, true);
                    }
                }
                int iRound = Math.round(c6298nP1.a);
                int iRound2 = Math.round(c6298nP1.b);
                int iRound3 = Math.round(c6298nP1.c);
                int iRound4 = Math.round(c6298nP1.d);
                region2.set(iRound, iRound2, iRound3, iRound4);
                if (i2 == i) {
                    i2 = -1;
                }
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (c6477o43.e) {
                        C6477o42 c6477o42J = c6477o43.j();
                        C6298nP1 c6298nP1E = (c6477o42J == null || (hi0 = c6477o42J.c) == null || !hi0.F()) ? a : c6477o42J.e();
                        c1495Oj1.i(i2, new C7013q42(c6477o43, new Rect(Math.round(c6298nP1E.a), Math.round(c6298nP1E.b), Math.round(c6298nP1E.c), Math.round(c6298nP1E.d))));
                        return;
                    } else {
                        if (i2 == -1) {
                            c1495Oj1.i(i2, new C7013q42(c6477o43, region2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                c1495Oj1.i(i2, new C7013q42(c6477o43, region2.getBounds()));
                List listH = C6477o42.h(c6477o43, true, 4);
                for (int size = listH.size() - 1; -1 < size; size--) {
                    b(region, c6477o42, c1495Oj1, (C6477o42) listH.get(size), region2);
                }
                if (f(c6477o43)) {
                    region.op(iRound, iRound2, iRound3, iRound4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final GA2 d(C5137j42 c5137j42) {
        InterfaceC0139Bi0 interfaceC0139Bi0;
        ArrayList arrayList = new ArrayList();
        C8352v42 c8352v42 = AbstractC4871i42.a;
        I0 i0 = (I0) Mh3.c(c5137j42, AbstractC4871i42.a);
        if (i0 == null || (interfaceC0139Bi0 = (InterfaceC0139Bi0) i0.b) == null || !((Boolean) interfaceC0139Bi0.k(arrayList)).booleanValue()) {
            return null;
        }
        return (GA2) arrayList.get(0);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0009 A[PHI: r2
  0x0009: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v1 java.lang.String), (r2v1 java.lang.String), (r2v0 java.lang.String) binds: [B:8:0x000d, B:10:0x0010, B:12:0x0016, B:4:0x0006] A[DONT_GENERATE, DONT_INLINE]] */
    public static List e(String str, String str2, boolean z) {
        if (str2 == null || AbstractC8011tn2.o(str2)) {
            str2 = "hi-IN";
            if (z || str == null || AbstractC8011tn2.o(str)) {
                str = str2;
            }
        } else {
            str = str2;
        }
        return str.equalsIgnoreCase("en-IN") ? Collections.singletonList("en-IN") : AbstractC6820pM.i(str, "en-IN");
    }

    public static final boolean f(C6477o42 c6477o42) {
        C5137j42 c5137j42 = c6477o42.d;
        if (!c5137j42.P) {
            Set setKeySet = c5137j42.O.keySet();
            if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    if (((C8352v42) it.next()).c) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static final AbstractC1465Oc g(C2089Uc c2089Uc, int i) {
        Object next;
        Iterator<T> it = c2089Uc.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((HI0) ((Map.Entry) next).getKey()).P != i);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (AbstractC1465Oc) entry.getValue();
        }
        return null;
    }

    public static final String j(int i) {
        if (C6058mW1.a(i, 0)) {
            return "android.widget.Button";
        }
        if (C6058mW1.a(i, 1)) {
            return "android.widget.CheckBox";
        }
        if (C6058mW1.a(i, 3)) {
            return "android.widget.RadioButton";
        }
        if (C6058mW1.a(i, 5)) {
            return "android.widget.ImageView";
        }
        if (C6058mW1.a(i, 6)) {
            return "android.widget.Spinner";
        }
        return null;
    }

    public abstract InputFilter[] c(InputFilter[] inputFilterArr);

    public abstract void h(boolean z);

    public abstract void i(boolean z);
}
