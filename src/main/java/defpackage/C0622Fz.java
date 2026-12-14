package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: Fz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0622Fz implements InterfaceC4303fy {
    public final InterfaceC1657Py O;
    public final NY P;
    public final TI2 Q;
    public final C0414Dz R;
    public final C0734Hb U;
    public C4949iM2 V;
    public NI2 b0;
    public C4530gn2 c0;
    public final IU1 d0;
    public final JU1 e0;
    public final ArrayList S = new ArrayList();
    public final ArrayList T = new ArrayList();
    public List W = Collections.emptyList();
    public InterfaceC9392yy X = AbstractC9660zy.a;
    public final Object Y = new Object();
    public boolean Z = true;
    public LQ a0 = null;

    public C0622Fz(LinkedHashSet linkedHashSet, C0734Hb c0734Hb, NY ny, C4035ey c4035ey) {
        InterfaceC1657Py interfaceC1657Py = (InterfaceC1657Py) linkedHashSet.iterator().next();
        this.O = interfaceC1657Py;
        this.R = new C0414Dz(new LinkedHashSet(linkedHashSet));
        this.U = c0734Hb;
        this.P = ny;
        this.Q = c4035ey;
        this.d0 = new IU1(interfaceC1657Py.k());
        this.e0 = new JU1(interfaceC1657Py.h());
    }

    public static Matrix q(Rect rect, Size size) {
        Re3.b("Cannot compute viewport crop rects zero sized sensor rect.", rect.width() > 0 && rect.height() > 0);
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    public static boolean x(C8540vm c8540vm, C6750p52 c6750p52) {
        LQ lq = c6750p52.f.b;
        LQ lq2 = c8540vm.d;
        if (lq2.f().size() != c6750p52.f.b.f().size()) {
            return true;
        }
        for (C0358Dl c0358Dl : lq2.f()) {
            if (!lq.a(c0358Dl) || !Objects.equals(lq.h(c0358Dl), lq2.h(c0358Dl))) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList z(ArrayList arrayList, List list) {
        ArrayList arrayList2 = new ArrayList(list);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((NI2) it.next()).getClass();
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                AbstractC9355yo2.m(it2.next());
                throw null;
            }
        }
        return arrayList2;
    }

    public final void A(LinkedHashSet linkedHashSet, boolean z) {
        boolean z2;
        C8540vm c8540vm;
        LQ lq;
        synchronized (this.Y) {
            try {
                NI2 ni2P = p(linkedHashSet);
                C4530gn2 c4530gn2S = s(linkedHashSet, z);
                ArrayList arrayList = new ArrayList(linkedHashSet);
                if (ni2P != null) {
                    arrayList.add(ni2P);
                }
                if (c4530gn2S != null) {
                    arrayList.add(c4530gn2S);
                    arrayList.removeAll(c4530gn2S.n.O);
                }
                ArrayList<NI2> arrayList2 = new ArrayList(arrayList);
                arrayList2.removeAll(this.T);
                ArrayList<NI2> arrayList3 = new ArrayList(arrayList);
                arrayList3.retainAll(this.T);
                ArrayList arrayList4 = new ArrayList(this.T);
                arrayList4.removeAll(arrayList);
                TI2 ti2 = (TI2) this.X.d(InterfaceC9392yy.a, TI2.a);
                TI2 ti3 = this.Q;
                HashMap map = new HashMap();
                for (NI2 ni2 : arrayList2) {
                    QI2 qi2F = ni2.f(false, ti2);
                    C4530gn2 c4530gn2 = c4530gn2S;
                    QI2 qi2F2 = ni2.f(true, ti3);
                    C0518Ez c0518Ez = new C0518Ez();
                    c0518Ez.a = qi2F;
                    c0518Ez.b = qi2F2;
                    map.put(ni2, c0518Ez);
                    c4530gn2S = c4530gn2;
                }
                C4530gn2 c4530gn3 = c4530gn2S;
                try {
                    try {
                        HashMap mapR = r(u(), this.O.h(), arrayList2, arrayList3, map);
                        B(arrayList, mapR);
                        ArrayList arrayListZ = z(arrayList, this.W);
                        ArrayList arrayList5 = new ArrayList(linkedHashSet);
                        arrayList5.removeAll(arrayList);
                        ArrayList arrayListZ2 = z(arrayList5, arrayListZ);
                        if (arrayListZ2.size() > 0) {
                            arrayListZ2.toString();
                        }
                        Iterator it = arrayList4.iterator();
                        while (it.hasNext()) {
                            ((NI2) it.next()).A(this.O);
                        }
                        this.O.f(arrayList4);
                        if (!arrayList4.isEmpty()) {
                            for (NI2 ni3 : arrayList3) {
                                if (mapR.containsKey(ni3) && (lq = (c8540vm = (C8540vm) mapR.get(ni3)).d) != null && x(c8540vm, ni3.l)) {
                                    ni3.g = ni3.v(lq);
                                }
                            }
                        }
                        for (NI2 ni4 : arrayList2) {
                            C0518Ez c0518Ez2 = (C0518Ez) map.get(ni4);
                            Objects.requireNonNull(c0518Ez2);
                            ni4.a(this.O, c0518Ez2.a, c0518Ez2.b);
                            C8540vm c8540vm2 = (C8540vm) mapR.get(ni4);
                            c8540vm2.getClass();
                            ni4.g = ni4.w(c8540vm2);
                        }
                        if (this.Z) {
                            this.O.e(arrayList2);
                        }
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            ((NI2) it2.next()).p();
                        }
                        this.S.clear();
                        this.S.addAll(linkedHashSet);
                        this.T.clear();
                        this.T.addAll(arrayList);
                        this.b0 = ni2P;
                        this.c0 = c4530gn3;
                    } catch (IllegalArgumentException e) {
                        e = e;
                        if (!z) {
                            synchronized (this.Y) {
                                z2 = this.X == AbstractC9660zy.a;
                            }
                            if (z2 && this.U.a != 2) {
                                A(linkedHashSet, true);
                                return;
                            }
                        }
                        throw e;
                    }
                } catch (IllegalArgumentException e2) {
                    e = e2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void B(ArrayList arrayList, HashMap map) {
        synchronized (this.Y) {
            try {
                if (this.V != null) {
                    boolean z = this.O.h().c() == 0;
                    Rect rectJ = this.O.k().j();
                    Rational rational = this.V.b;
                    int iH = this.O.h().h(this.V.c);
                    C4949iM2 c4949iM2 = this.V;
                    HashMap mapA = AbstractC6637of3.a(rectJ, z, rational, iH, c4949iM2.a, c4949iM2.d, map);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        NI2 ni2 = (NI2) it.next();
                        Rect rect = (Rect) mapA.get(ni2);
                        rect.getClass();
                        ni2.z(rect);
                        Rect rectJ2 = this.O.k().j();
                        C8540vm c8540vm = (C8540vm) map.get(ni2);
                        c8540vm.getClass();
                        ni2.y(q(rectJ2, c8540vm.a));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC4303fy
    public final InterfaceC1449Ny a() {
        return this.e0;
    }

    public final void o() {
        synchronized (this.Y) {
            try {
                if (!this.Z) {
                    this.O.e(this.T);
                    synchronized (this.Y) {
                        try {
                            if (this.a0 != null) {
                                this.O.k().e(this.a0);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    Iterator it = this.T.iterator();
                    while (it.hasNext()) {
                        ((NI2) it.next()).p();
                    }
                    this.Z = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a6  */
    public final NI2 p(LinkedHashSet linkedHashSet) {
        boolean z;
        boolean z2;
        NI2 ni2C;
        synchronized (this.Y) {
            try {
                synchronized (this.Y) {
                    z = false;
                    z2 = ((Integer) this.X.d(InterfaceC9392yy.b, 0)).intValue() == 1;
                }
                if (z2) {
                    Iterator it = linkedHashSet.iterator();
                    boolean z3 = false;
                    boolean z4 = false;
                    while (it.hasNext()) {
                        NI2 ni2 = (NI2) it.next();
                        if (ni2 instanceof HK1) {
                            z4 = true;
                        } else if (ni2 instanceof C9653zw0) {
                            z3 = true;
                        }
                    }
                    if (!z3 || z4) {
                        Iterator it2 = linkedHashSet.iterator();
                        boolean z5 = false;
                        while (it2.hasNext()) {
                            NI2 ni3 = (NI2) it2.next();
                            if (ni3 instanceof HK1) {
                                z = true;
                            } else if (ni3 instanceof C9653zw0) {
                                z5 = true;
                            }
                        }
                        if (!z || z5) {
                            ni2C = null;
                        } else {
                            NI2 ni4 = this.b0;
                            if (ni4 instanceof C9653zw0) {
                                ni2C = ni4;
                            } else {
                                C8849ww0 c8849ww0 = new C8849ww0(0);
                                c8849ww0.b.p(InterfaceC1960Sv2.A, "ImageCapture-Extra");
                                ni2C = c8849ww0.c();
                            }
                        }
                    } else {
                        NI2 ni5 = this.b0;
                        if (ni5 instanceof HK1) {
                            ni2C = ni5;
                        } else {
                            C8849ww0 c8849ww1 = new C8849ww0(1);
                            c8849ww1.b.p(InterfaceC1960Sv2.A, "Preview-Extra");
                            HK1 hk1D = c8849ww1.d();
                            hk1D.E(new C5407k5(3));
                            ni2C = hk1D;
                        }
                    }
                } else {
                    ni2C = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ni2C;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0135 A[PHI: r0
  0x0135: PHI (r0v24 java.util.ArrayList) = (r0v9 java.util.ArrayList), (r0v15 java.util.ArrayList) binds: [B:42:0x0133, B:47:0x0159] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x019e  */
    public final HashMap r(int i, InterfaceC1449Ny interfaceC1449Ny, ArrayList arrayList, ArrayList arrayList2, HashMap map) {
        NY ny;
        Rect rectJ;
        Size size;
        HashMap map2;
        Size size2;
        Rational rational;
        Rational rational2;
        Rational rational3;
        int i2 = i;
        InterfaceC1449Ny interfaceC1449Ny2 = interfaceC1449Ny;
        ArrayList arrayList3 = new ArrayList();
        String strE = interfaceC1449Ny.e();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        Iterator it = arrayList2.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            ny = this.P;
            if (!zHasNext) {
                break;
            }
            NI2 ni2 = (NI2) it.next();
            int iO = ni2.f.o();
            C8540vm c8540vm = ni2.g;
            Size size3 = c8540vm != null ? c8540vm.a : null;
            C6412np2 c6412np2 = (C6412np2) ((HashMap) ny.P).get(strE);
            C9076xm c9076xmA = c6412np2 != null ? C9076xm.a(i2, iO, size3, c6412np2.h(iO)) : null;
            int iO2 = ni2.f.o();
            C8540vm c8540vm2 = ni2.g;
            Size size4 = c8540vm2 != null ? c8540vm2.a : null;
            c8540vm2.getClass();
            ArrayList arrayList4 = new ArrayList();
            if (ni2 instanceof C4530gn2) {
                Iterator it2 = ((C4530gn2) ni2).n.O.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(((NI2) it2.next()).f.m());
                }
            } else {
                arrayList4.add(ni2.f.m());
            }
            Iterator it3 = it;
            C6661ol c6661ol = new C6661ol(c9076xmA, iO2, size4, c8540vm2.b, arrayList4, ni2.g.d, (Range) ni2.f.d(QI2.J, null));
            arrayList3.add(c6661ol);
            map4.put(c6661ol, ni2);
            map3.put(ni2, ni2.g);
            it = it3;
        }
        if (arrayList.isEmpty()) {
            return map3;
        }
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        try {
            rectJ = this.O.k().j();
        } catch (NullPointerException unused) {
            rectJ = null;
        }
        if (rectJ != null) {
            RectF rectF = CE2.a;
            size = new Size(rectJ.width(), rectJ.height());
        } else {
            size = null;
        }
        C2881ae0 c2881ae0 = new C2881ae0(interfaceC1449Ny2, size);
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            NI2 ni3 = (NI2) it4.next();
            C0518Ez c0518Ez = (C0518Ez) map.get(ni3);
            QI2 qi2M = ni3.m(interfaceC1449Ny2, c0518Ez.a, c0518Ez.b);
            map5.put(qi2M, ni3);
            InterfaceC0199Bx0 interfaceC0199Bx0 = (InterfaceC0199Bx0) qi2M;
            List list = (List) interfaceC0199Bx0.d(InterfaceC0199Bx0.v, null);
            ArrayList arrayList5 = list != null ? new ArrayList(list) : null;
            if (arrayList5 != null) {
                map2 = map5;
            } else {
                C0358Dl c0358Dl = InterfaceC0199Bx0.u;
                if (((C4980iU1) interfaceC0199Bx0.d(c0358Dl, null)) == null) {
                    arrayList5 = c2881ae0.c(qi2M);
                    C8471vX c8471vX = (C8471vX) c2881ae0.d;
                    c8471vX.getClass();
                    if (arrayList5.isEmpty()) {
                        map2 = map5;
                    } else {
                        ArrayList arrayList6 = new ArrayList(arrayList5);
                        Collections.sort(arrayList6, new C3611dN(true));
                        ArrayList arrayList7 = new ArrayList();
                        InterfaceC0199Bx0 interfaceC0199Bx1 = (InterfaceC0199Bx0) qi2M;
                        Size size5 = (Size) interfaceC0199Bx1.d(InterfaceC0199Bx0.s, null);
                        Size size6 = (Size) arrayList6.get(0);
                        if (size5 == null) {
                            size2 = size6;
                        } else if (AbstractC2504Yb2.a(size6) < size5.getHeight() * size5.getWidth()) {
                            size2 = size6;
                        } else {
                            size2 = size5;
                        }
                        Size sizeC = c8471vX.c(interfaceC0199Bx1);
                        Size size7 = AbstractC2504Yb2.c;
                        int iA = AbstractC2504Yb2.a(size7);
                        Size size8 = AbstractC2504Yb2.a(size2) < iA ? AbstractC2504Yb2.a : (sizeC == null || sizeC.getWidth() * sizeC.getHeight() >= iA) ? size7 : sizeC;
                        Iterator it5 = arrayList6.iterator();
                        while (it5.hasNext()) {
                            Iterator it6 = it5;
                            Size size9 = (Size) it5.next();
                            HashMap map7 = map5;
                            if (AbstractC2504Yb2.a(size9) <= size2.getHeight() * size2.getWidth()) {
                                if (size9.getHeight() * size9.getWidth() >= AbstractC2504Yb2.a(size8) && !arrayList7.contains(size9)) {
                                    arrayList7.add(size9);
                                }
                            }
                            it5 = it6;
                            map5 = map7;
                        }
                        map2 = map5;
                        if (arrayList7.isEmpty()) {
                            throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size8 + "\nmaxSize = " + size2 + "\ninitial size list: " + arrayList6);
                        }
                        C0358Dl c0358Dl2 = InterfaceC0199Bx0.m;
                        if (interfaceC0199Bx1.a(c0358Dl2)) {
                            int iIntValue = ((Integer) interfaceC0199Bx1.h(c0358Dl2)).intValue();
                            boolean z = c8471vX.c;
                            if (iIntValue == 0) {
                                rational3 = z ? AbstractC1178Li.a : AbstractC1178Li.b;
                            } else if (iIntValue != 1) {
                                rational3 = null;
                            } else {
                                rational3 = z ? AbstractC1178Li.c : AbstractC1178Li.d;
                            }
                            rational = rational3;
                        } else {
                            Size sizeC2 = c8471vX.c(interfaceC0199Bx1);
                            if (sizeC2 != null) {
                                Iterator it7 = C2881ae0.d(arrayList7).iterator();
                                while (true) {
                                    if (!it7.hasNext()) {
                                        rational2 = new Rational(sizeC2.getWidth(), sizeC2.getHeight());
                                        break;
                                    }
                                    Rational rational4 = (Rational) it7.next();
                                    if (AbstractC1178Li.a(sizeC2, rational4, AbstractC2504Yb2.c)) {
                                        rational2 = rational4;
                                        break;
                                    }
                                }
                                rational = rational2;
                            } else {
                                rational = null;
                            }
                        }
                        if (sizeC == null) {
                            sizeC = (Size) interfaceC0199Bx1.d(InterfaceC0199Bx0.r, null);
                        }
                        ArrayList arrayList8 = new ArrayList();
                        new HashMap();
                        if (rational == null) {
                            arrayList8.addAll(arrayList7);
                            if (sizeC != null) {
                                C2881ae0.k(arrayList8, sizeC, true);
                            }
                        } else {
                            HashMap mapF = C2881ae0.f(arrayList7);
                            if (sizeC != null) {
                                Iterator it8 = mapF.keySet().iterator();
                                while (it8.hasNext()) {
                                    C2881ae0.k((List) mapF.get((Rational) it8.next()), sizeC, true);
                                }
                            }
                            ArrayList arrayList9 = new ArrayList(mapF.keySet());
                            Collections.sort(arrayList9, new C1074Ki(rational, (Rational) c8471vX.d));
                            Iterator it9 = arrayList9.iterator();
                            while (it9.hasNext()) {
                                for (Size size10 : (List) mapF.get((Rational) it9.next())) {
                                    if (!arrayList8.contains(size10)) {
                                        arrayList8.add(size10);
                                    }
                                }
                            }
                        }
                        arrayList5 = arrayList8;
                    }
                } else {
                    map2 = map5;
                    C4980iU1 c4980iU1 = (C4980iU1) interfaceC0199Bx0.h(c0358Dl);
                    ArrayList arrayListC = c2881ae0.c(qi2M);
                    if (!((Boolean) qi2M.d(QI2.L, Boolean.FALSE)).booleanValue()) {
                        int iO3 = qi2M.o();
                        if (c4980iU1.c == 1) {
                            ArrayList arrayList10 = new ArrayList();
                            arrayList10.addAll(arrayListC);
                            arrayList10.addAll(((InterfaceC1449Ny) c2881ae0.b).g(iO3));
                            Collections.sort(arrayList10, new C3611dN(true));
                            arrayListC = arrayList10;
                        }
                    }
                    Rg3 rg3 = c4980iU1.a;
                    HashMap mapF2 = C2881ae0.f(arrayListC);
                    rg3.getClass();
                    Rational rational5 = c2881ae0.a ? AbstractC1178Li.a : AbstractC1178Li.b;
                    ArrayList<Rational> arrayList11 = new ArrayList(mapF2.keySet());
                    Collections.sort(arrayList11, new C1074Ki(rational5, (Rational) c2881ae0.c));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Rational rational6 : arrayList11) {
                        linkedHashMap.put(rational6, (List) mapF2.get(rational6));
                    }
                    InterfaceC0199Bx0 interfaceC0199Bx2 = (InterfaceC0199Bx0) qi2M;
                    Size size11 = (Size) interfaceC0199Bx2.d(InterfaceC0199Bx0.s, null);
                    if (size11 != null) {
                        Size size12 = AbstractC2504Yb2.a;
                        int height = size11.getHeight() * size11.getWidth();
                        Iterator it10 = linkedHashMap.keySet().iterator();
                        while (it10.hasNext()) {
                            List<Size> list2 = (List) linkedHashMap.get((Rational) it10.next());
                            ArrayList arrayList12 = new ArrayList();
                            for (Size size13 : list2) {
                                if (AbstractC2504Yb2.a(size13) <= height) {
                                    arrayList12.add(size13);
                                }
                            }
                            list2.clear();
                            list2.addAll(arrayList12);
                        }
                    }
                    C5246jU1 c5246jU1 = c4980iU1.b;
                    if (c5246jU1 != null) {
                        Iterator it11 = linkedHashMap.keySet().iterator();
                        while (it11.hasNext()) {
                            List list3 = (List) linkedHashMap.get((Rational) it11.next());
                            if (!list3.isEmpty() && !c5246jU1.equals(C5246jU1.c)) {
                                int i3 = c5246jU1.b;
                                Size size14 = c5246jU1.a;
                                if (i3 == 0) {
                                    boolean zContains = list3.contains(size14);
                                    list3.clear();
                                    if (zContains) {
                                        list3.add(size14);
                                    }
                                } else if (i3 == 1) {
                                    C2881ae0.k(list3, size14, true);
                                } else if (i3 == 2) {
                                    C2881ae0.k(list3, size14, false);
                                } else if (i3 == 3) {
                                    C2881ae0.l(list3, size14, true);
                                } else if (i3 == 4) {
                                    C2881ae0.l(list3, size14, false);
                                }
                            }
                        }
                    }
                    arrayList5 = new ArrayList();
                    Iterator it12 = linkedHashMap.values().iterator();
                    while (it12.hasNext()) {
                        for (Size size15 : (List) it12.next()) {
                            if (!arrayList5.contains(size15)) {
                                arrayList5.add(size15);
                            }
                        }
                    }
                    ((Integer) interfaceC0199Bx2.d(InterfaceC0199Bx0.n, 0)).getClass();
                }
            }
            map6.put(qi2M, arrayList5);
            i2 = i;
            interfaceC1449Ny2 = interfaceC1449Ny;
            it4 = it4;
            map4 = map4;
            map3 = map3;
            map5 = map2;
        }
        HashMap map8 = map3;
        HashMap map9 = map4;
        Pair pairC = ny.C(i2, strE, arrayList3, map6);
        for (Map.Entry entry : map5.entrySet()) {
            map8.put((NI2) entry.getValue(), (C8540vm) ((Map) pairC.first).get(entry.getKey()));
        }
        for (Map.Entry entry2 : ((Map) pairC.second).entrySet()) {
            HashMap map10 = map9;
            if (map10.containsKey(entry2.getKey())) {
                map8.put((NI2) map10.get(entry2.getKey()), (C8540vm) entry2.getValue());
            }
            map9 = map10;
        }
        return map8;
    }

    public final C4530gn2 s(LinkedHashSet linkedHashSet, boolean z) {
        boolean z2;
        synchronized (this.Y) {
            try {
                HashSet<NI2> hashSetV = v(linkedHashSet, z);
                if (hashSetV.size() < 2) {
                    return null;
                }
                C4530gn2 c4530gn2 = this.c0;
                if (c4530gn2 != null && c4530gn2.n.O.equals(hashSetV)) {
                    C4530gn2 c4530gn3 = this.c0;
                    Objects.requireNonNull(c4530gn3);
                    return c4530gn3;
                }
                int[] iArr = {1, 2, 4};
                HashSet hashSet = new HashSet();
                for (NI2 ni2 : hashSetV) {
                    for (int i = 0; i < 3; i++) {
                        int i2 = iArr[i];
                        Iterator it = ni2.i().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z2 = false;
                                break;
                            }
                            int iIntValue = ((Integer) it.next()).intValue();
                            if ((i2 & iIntValue) == iIntValue) {
                                z2 = true;
                                break;
                            }
                        }
                        if (z2) {
                            if (hashSet.contains(Integer.valueOf(i2))) {
                                return null;
                            }
                            hashSet.add(Integer.valueOf(i2));
                        }
                    }
                }
                return new C4530gn2(this.O, hashSetV, this.Q);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t() {
        synchronized (this.Y) {
            if (this.Z) {
                this.O.f(new ArrayList(this.T));
                synchronized (this.Y) {
                    InterfaceC0202By interfaceC0202ByK = this.O.k();
                    this.a0 = interfaceC0202ByK.b();
                    interfaceC0202ByK.f();
                }
                this.Z = false;
            }
        }
    }

    public final int u() {
        synchronized (this.Y) {
            try {
                return this.U.a == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final HashSet v(LinkedHashSet linkedHashSet, boolean z) {
        int i;
        HashSet hashSet = new HashSet();
        synchronized (this.Y) {
            Iterator it = this.W.iterator();
            if (it.hasNext()) {
                AbstractC9355yo2.m(it.next());
                throw null;
            }
            i = z ? 3 : 0;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            NI2 ni2 = (NI2) it2.next();
            Re3.b("Only support one level of sharing for now.", !(ni2 instanceof C4530gn2));
            Iterator it3 = ni2.i().iterator();
            while (it3.hasNext()) {
                int iIntValue = ((Integer) it3.next()).intValue();
                if ((i & iIntValue) == iIntValue) {
                    hashSet.add(ni2);
                    break;
                }
            }
        }
        return hashSet;
    }

    public final List w() {
        ArrayList arrayList;
        synchronized (this.Y) {
            arrayList = new ArrayList(this.S);
        }
        return arrayList;
    }

    public final void y(ArrayList arrayList) {
        synchronized (this.Y) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.S);
            linkedHashSet.removeAll(arrayList);
            A(linkedHashSet, false);
        }
    }
}
