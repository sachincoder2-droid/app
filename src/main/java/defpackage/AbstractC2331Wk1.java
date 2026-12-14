package defpackage;

import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: Wk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2331Wk1 {
    public static final DateTimeFormatter a = DateTimeFormatter.ofPattern("d MMM, h:mm a", Locale.ENGLISH);

    public static final void a(int i, C7639sQ c7639sQ) {
        InterfaceC6123mk1 interfaceC6123mk1;
        HashSet hashSet;
        c7639sQ.d0(2077346990);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context applicationContext = ((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            c7639sQ.b0(1755974954);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            H53 h53 = H53.Y;
            if (objQ == c6536oI) {
                objQ = T03.h(null, h53);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ;
            Object objI = AbstractC9355yo2.i(1755977385, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(null, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(1755979698, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = R03.d(0);
                c7639sQ.l0(objI2);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objI2;
            Object objI3 = AbstractC9355yo2.i(1755981318, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h(null, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
            c7639sQ.r(false);
            A03.e(c7639sQ, new C1084Kk1(null, interfaceC6123mk2, interfaceC6123mk3, applicationContext), Integer.valueOf(c8322uy1.h()));
            C8853wx0 c8853wx0 = (C8853wx0) interfaceC6123mk2.getValue();
            AbstractC4304fy0 abstractC4304fy0 = (AbstractC4304fy0) interfaceC6123mk3.getValue();
            c7639sQ.b0(1755999794);
            boolean zG = c7639sQ.g(c8853wx0) | c7639sQ.g(abstractC4304fy0);
            Object objQ2 = c7639sQ.Q();
            if (zG || objQ2 == c6536oI) {
                C8853wx0 c8853wx1 = (C8853wx0) interfaceC6123mk2.getValue();
                if (c8853wx1 != null) {
                    ConcurrentHashMap.KeySetView keySetView = AbstractC9121xx0.a;
                    AbstractC4304fy0 abstractC4304fy1 = (AbstractC4304fy0) interfaceC6123mk3.getValue();
                    C2966ay0 c2966ay0 = abstractC4304fy1 instanceof C2966ay0 ? (C2966ay0) abstractC4304fy1 : null;
                    List list = c2966ay0 != null ? c2966ay0.a : null;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ArrayList arrayList = new ArrayList();
                    List<C8585vx0> list2 = c8853wx1.a;
                    for (Object obj : list2) {
                        InterfaceC6123mk1 interfaceC6123mk5 = interfaceC6123mk3;
                        if (((C8585vx0) obj).i > jCurrentTimeMillis) {
                            arrayList.add(obj);
                        }
                        interfaceC6123mk3 = interfaceC6123mk5;
                    }
                    interfaceC6123mk1 = interfaceC6123mk3;
                    ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new C6442nx0((C8585vx0) it.next()));
                    }
                    HashSet hashSet2 = new HashSet();
                    hashSet2.addAll(c8853wx1.c);
                    for (C8585vx0 c8585vx0 : list2) {
                        if (c8585vx0.j.length() > 0) {
                            hashSet2.add(c8585vx0.j);
                        }
                    }
                    HashSet hashSet3 = new HashSet();
                    if (list == null) {
                        list = Q50.O;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        C6042mS1 c6042mS1 = (C6042mS1) next;
                        Iterator it3 = it2;
                        if (hashSet2.contains(c6042mS1.a) || !hashSet3.add(c6042mS1.a)) {
                            hashSet = hashSet3;
                        } else {
                            hashSet = hashSet3;
                            long j = c6042mS1.d;
                            if (j == 0 || j > jCurrentTimeMillis) {
                                arrayList3.add(next);
                            }
                        }
                        it2 = it3;
                        hashSet3 = hashSet;
                    }
                    ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
                    Iterator it4 = arrayList3.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(new C6710ox0((C6042mS1) it4.next()));
                    }
                    objQ2 = AbstractC6552oM.k0(AbstractC6552oM.c0(arrayList4, arrayList2), new BT(28));
                } else {
                    interfaceC6123mk1 = interfaceC6123mk3;
                    objQ2 = null;
                }
                c7639sQ.l0(objQ2);
            } else {
                interfaceC6123mk1 = interfaceC6123mk3;
            }
            List list3 = (List) objQ2;
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1B = T03.b(C7950ta2.b, c7639sQ);
            c7639sQ.b0(1756013531);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == c6536oI) {
                objQ3 = T03.h(null, h53);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            A03.f((String) interfaceC6123mk1B.getValue(), list3, new C1291Mk1(list3, interfaceC6123mk1B, interfaceC6123mk4, (InterfaceC6123mk1) objQ3, applicationContext, interfaceC6123mk2, null), c7639sQ);
            C2234Vm0 c2234Vm0 = new C2234Vm0(2);
            FillElement fillElement = d.c;
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            C8427vM c8427vM = new C8427vM(C4506gi.c().f);
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1A = a.a(fillElement, C0675Gm0.d0(AbstractC6820pM.i(c8427vM, new C8427vM(C4506gi.c().s)), 0.0f, 0.0f, 14), null, 6);
            float f = AbstractC7156qc1.d;
            C2175Ux1 c2175Ux1 = new C2175Ux1(f, f, f, f);
            Ki3 ki3 = AbstractC8255ui.a;
            float f2 = AbstractC7156qc1.c;
            AbstractC2899ah3.a(c2234Vm0, interfaceC3170bi1A, null, c2175Ux1, false, AbstractC8255ui.g(f2), AbstractC8255ui.g(f2), null, false, new C5670l4((Object) list3, interfaceC6123mk1, (Object) c8322uy1, interfaceC6123mk4, 21), c7639sQ, 1772544);
            AbstractC6978px0 abstractC6978px0 = (AbstractC6978px0) interfaceC6123mk4.getValue();
            if (abstractC6978px0 != null) {
                c7639sQ.b0(-1069807265);
                Object objQ4 = c7639sQ.Q();
                if (objQ4 == c6536oI) {
                    objQ4 = new O91(interfaceC6123mk4, 4);
                    c7639sQ.l0(objQ4);
                }
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ4;
                Object objI4 = AbstractC9355yo2.i(-1069806342, c7639sQ, false);
                if (objI4 == c6536oI) {
                    objI4 = new C8250uh(19, c8322uy1);
                    c7639sQ.l0(objI4);
                }
                c7639sQ.r(false);
                b(abstractC6978px0, interfaceC0035Ai0, (InterfaceC0035Ai0) objI4, c7639sQ, 432);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6233n91(i, 3);
        }
    }

    public static final void b(AbstractC6978px0 abstractC6978px0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C7639sQ c7639sQ, int i) {
        int i2;
        C8585vx0 c8585vx0;
        c7639sQ.d0(-1887494126);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(abstractC6978px0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Context applicationContext = context.getApplicationContext();
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            Object objB = abstractC6978px0.b();
            c7639sQ.b0(-1309506275);
            boolean zG = c7639sQ.g(objB);
            Object objQ2 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (zG || objQ2 == obj) {
                objQ2 = T03.h(null, h53);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
            c7639sQ.r(false);
            Object objB2 = abstractC6978px0.b();
            c7639sQ.b0(-1309504168);
            boolean zG2 = c7639sQ.g(objB2);
            Object objQ3 = c7639sQ.Q();
            if (zG2 || objQ3 == obj) {
                objQ3 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objQ3);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ3;
            c7639sQ.r(false);
            Object objB3 = abstractC6978px0.b();
            c7639sQ.b0(-1309499900);
            boolean zG3 = c7639sQ.g(objB3);
            Object objQ4 = c7639sQ.Q();
            if (zG3 || objQ4 == obj) {
                C6442nx0 c6442nx0 = abstractC6978px0 instanceof C6442nx0 ? (C6442nx0) abstractC6978px0 : null;
                objQ4 = T03.h((c6442nx0 == null || (c8585vx0 = c6442nx0.a) == null) ? null : c8585vx0.b, h53);
                c7639sQ.l0(objQ4);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objQ4;
            c7639sQ.r(false);
            String str = (String) interfaceC6123mk3.getValue();
            c7639sQ.b0(-1309493365);
            boolean zG4 = c7639sQ.g(interfaceC6123mk3);
            Object objQ5 = c7639sQ.Q();
            if (zG4 || objQ5 == obj) {
                objQ5 = new C4187fX0(interfaceC6123mk3, 8);
                c7639sQ.l0(objQ5);
            }
            c7639sQ.r(false);
            A03.a(str, (InterfaceC0139Bi0) objQ5, c7639sQ);
            Z93.a(interfaceC0035Ai0, new WZ(3), ZF2.m(-1662608677, c7639sQ, new C9244yP0(abstractC6978px0, T03.m(C8386vB2.a, abstractC6978px0.b(), (String) interfaceC6123mk3.getValue(), new C2019Tk1(null, interfaceC6123mk3, applicationContext), c7639sQ, 4102), interfaceC6123mk1, interfaceC0035Ai0, (C3639dU) wu, interfaceC6123mk2, applicationContext, interfaceC0035Ai1, interfaceC6123mk3, context, 1)), c7639sQ, ((i3 >> 3) & 14) | 432, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01((Object) abstractC6978px0, interfaceC0035Ai0, (InterfaceC0347Di0) interfaceC0035Ai1, i, 6);
        }
    }

    public static final void c(int i, int i2, C7639sQ c7639sQ) {
        int i3;
        c7639sQ.d0(1908994932);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C1206Lp c1206Lp = C8289uq0.b0;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(c2527Yh1, AbstractC7156qc1.b);
            MM mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ, 48);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            C6986pz0 c6986pz0K = AbstractC6726p03.K();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            AbstractC3760dw0.a(c6986pz0K, null, d.l(c2527Yh1, 28), C4506gi.c().q, c7639sQ, 432, 0);
            String strD = PU1.d(c2527Yh1, AbstractC7156qc1.a, c7639sQ, i, c7639sQ);
            ZA2 za2R = C6536oI.R();
            c4506gi.a();
            DA2.b(strD, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R, c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5436kB(i, i2, 1);
        }
    }

    public static final void d(AbstractC6978px0 abstractC6978px0, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1218203384);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(abstractC6978px0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            float f = AbstractC7156qc1.b;
            AbstractC4743hb3.b(null, interfaceC0035Ai0, null, 0L, null, 0.0f, new C2175Ux1(f, f, f, f), ZF2.m(-728388776, c7639sQ, new C3410cd(abstractC6978px0, 19)), c7639sQ, (i2 & 112) | 14155776, 61);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1395Nk1(abstractC6978px0, interfaceC0035Ai0, i, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(Context context, AbstractC6978px0 abstractC6978px0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        C1811Rk1 c1811Rk1;
        String str;
        if (interfaceC4174fU instanceof C1811Rk1) {
            c1811Rk1 = (C1811Rk1) interfaceC4174fU;
            int i = c1811Rk1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1811Rk1.V = i - Integer.MIN_VALUE;
            } else {
                c1811Rk1 = new C1811Rk1(interfaceC4174fU);
            }
        } else {
            c1811Rk1 = new C1811Rk1(interfaceC4174fU);
        }
        Object objH = c1811Rk1.U;
        XU xu = XU.O;
        int i2 = c1811Rk1.V;
        if (i2 == 0) {
            Gg3.i(objH);
            String str2 = (String) interfaceC6123mk1.getValue();
            if (str2 != null && (((AbstractC9458zB2) interfaceC6123mk2.getValue()) instanceof C9190yB2)) {
                return str2;
            }
            interfaceC6123mk3.setValue(new Integer(R.string.toolsui_images_working));
            C5642ky0 c5642ky0 = C5642ky0.a;
            c1811Rk1.R = interfaceC0035Ai0;
            c1811Rk1.S = interfaceC6123mk1;
            c1811Rk1.T = interfaceC6123mk3;
            c1811Rk1.V = 1;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C4572gy0(null, abstractC6978px0, context), c1811Rk1);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6123mk3 = c1811Rk1.T;
            interfaceC6123mk1 = c1811Rk1.S;
            interfaceC0035Ai0 = c1811Rk1.R;
            Gg3.i(objH);
        }
        AbstractC2694Zx0 abstractC2694Zx0 = (AbstractC2694Zx0) objH;
        interfaceC6123mk3.setValue(new Integer(h(abstractC2694Zx0)));
        if (abstractC2694Zx0 instanceof C2486Xx0) {
            interfaceC0035Ai0.a();
            str = ((C2486Xx0) abstractC2694Zx0).a;
        } else if (abstractC2694Zx0 instanceof C1862Rx0) {
            str = ((C1862Rx0) abstractC2694Zx0).a;
            if (str.length() == 0) {
                str = null;
            }
        } else {
            str = null;
        }
        if (str == null) {
            return null;
        }
        interfaceC6123mk1.setValue(str);
        return str;
    }

    public static final void f(InterfaceC6123mk1 interfaceC6123mk1, boolean z) {
        interfaceC6123mk1.setValue(Boolean.valueOf(z));
    }

    public static final void g(AbstractC9458zB2 abstractC9458zB2, boolean z, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1352943312);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(abstractC9458zB2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else if (abstractC9458zB2 instanceof C9190yB2) {
            c7639sQ.b0(-1397028283);
            AbstractC5030if3.b(((C9190yB2) abstractC9458zB2).a, null, d.c, z ? C6044mT.a : C6044mT.b, c7639sQ, 440, 232);
            c7639sQ.r(false);
        } else if (AbstractC2894ag3.b(abstractC9458zB2, C8386vB2.a)) {
            c7639sQ.b0(-1397022797);
            c7639sQ.r(false);
        } else if (AbstractC2894ag3.b(abstractC9458zB2, C8654wB2.a)) {
            c7639sQ.b0(-1397021798);
            c(R.string.toolsui_images_not_in_gallery, 0, c7639sQ);
            c7639sQ.r(false);
        } else if (AbstractC2894ag3.b(abstractC9458zB2, C8922xB2.a)) {
            c7639sQ.b0(-1397019563);
            c(R.string.toolsui_images_on_server, 0, c7639sQ);
            c7639sQ.r(false);
        } else {
            c7639sQ.b0(-357891021);
            c7639sQ.r(false);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new H4(abstractC9458zB2, z, i, 2);
        }
    }

    public static final int h(AbstractC2694Zx0 abstractC2694Zx0) {
        if (abstractC2694Zx0 instanceof C2486Xx0) {
            return R.string.toolsui_images_saved;
        }
        if (abstractC2694Zx0 instanceof C1862Rx0) {
            return R.string.toolsui_images_already;
        }
        if (AbstractC2894ag3.b(abstractC2694Zx0, C1966Sx0.a)) {
            return R.string.toolsui_images_gone;
        }
        if (AbstractC2894ag3.b(abstractC2694Zx0, C2070Tx0.a)) {
            return R.string.toolsui_images_needs_session;
        }
        if (AbstractC2894ag3.b(abstractC2694Zx0, C2590Yx0.a)) {
            return R.string.toolsui_images_unreachable;
        }
        if (AbstractC2894ag3.b(abstractC2694Zx0, C2278Vx0.a)) {
            return R.string.toolsui_images_refused;
        }
        if (AbstractC2894ag3.b(abstractC2694Zx0, C2174Ux0.a)) {
            return R.string.toolsui_images_not_picture;
        }
        if (AbstractC2894ag3.b(abstractC2694Zx0, C2382Wx0.a)) {
            return R.string.toolsui_images_save_failed;
        }
        throw new C6288nN();
    }
}
