package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: cm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3454cm1 {
    public int A;
    public final ArrayList B;
    public final C3398ca2 C;
    public final XN1 D;
    public final Context a;
    public final Activity b;
    public C2647Zl1 c;
    public Bundle d;
    public Parcelable[] e;
    public boolean f;
    public final C8791wi g;
    public final C2544Yl2 h;
    public final C2544Yl2 i;
    public final ZN1 j;
    public final LinkedHashMap k;
    public final LinkedHashMap l;
    public final LinkedHashMap m;
    public final LinkedHashMap n;
    public InterfaceC6289nN0 o;
    public C1711Ql1 p;
    public final CopyOnWriteArrayList q;
    public EnumC3344cN0 r;
    public final C9138y1 s;
    public final C5537ka0 t;
    public final boolean u;
    public final C8542vm1 v;
    public final LinkedHashMap w;
    public InterfaceC0139Bi0 x;
    public InterfaceC0139Bi0 y;
    public final LinkedHashMap z;

    public C3454cm1(Context context) {
        this.a = context;
        for (Object obj : Z42.h(context, C0880Il1.R)) {
            if (((Context) obj) instanceof Activity) {
                this.b = (Activity) obj;
                this.g = new C8791wi();
                Q50 q50 = Q50.O;
                this.h = U63.a(q50);
                C2544Yl2 c2544Yl2A = U63.a(q50);
                this.i = c2544Yl2A;
                this.j = new ZN1(c2544Yl2A);
                this.k = new LinkedHashMap();
                this.l = new LinkedHashMap();
                this.m = new LinkedHashMap();
                this.n = new LinkedHashMap();
                this.q = new CopyOnWriteArrayList();
                this.r = EnumC3344cN0.P;
                this.s = new C9138y1(this, 1);
                this.t = new C5537ka0(this, 2);
                this.u = true;
                C8542vm1 c8542vm1 = new C8542vm1();
                this.v = c8542vm1;
                this.w = new LinkedHashMap();
                this.z = new LinkedHashMap();
                c8542vm1.a(new C3187bm1(c8542vm1));
                c8542vm1.a(new E2(this.a));
                this.B = new ArrayList();
                C3398ca2 c3398ca2B = A63.b(1, 0, 2, 2);
                this.C = c3398ca2B;
                this.D = new XN1(c3398ca2B);
            }
        }
        obj = null;
        this.b = (Activity) obj;
        this.g = new C8791wi();
        Q50 q51 = Q50.O;
        this.h = U63.a(q51);
        C2544Yl2 c2544Yl2A2 = U63.a(q51);
        this.i = c2544Yl2A2;
        this.j = new ZN1(c2544Yl2A2);
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.m = new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.q = new CopyOnWriteArrayList();
        this.r = EnumC3344cN0.P;
        this.s = new C9138y1(this, 1);
        this.t = new C5537ka0(this, 2);
        this.u = true;
        C8542vm1 c8542vm2 = new C8542vm1();
        this.v = c8542vm2;
        this.w = new LinkedHashMap();
        this.z = new LinkedHashMap();
        c8542vm2.a(new C3187bm1(c8542vm2));
        c8542vm2.a(new E2(this.a));
        this.B = new ArrayList();
        C3398ca2 c3398ca2B2 = A63.b(1, 0, 2, 2);
        this.C = c3398ca2B2;
        this.D = new XN1(c3398ca2B2);
    }

    public static /* synthetic */ void o(C3454cm1 c3454cm1, C1192Ll1 c1192Ll1) {
        c3454cm1.n(c1192Ll1, false, new C8791wi());
    }

    public final void a(AbstractC2439Xl1 abstractC2439Xl1, Bundle bundle, C1192Ll1 c1192Ll1, List list) {
        Object objPrevious;
        Object objPrevious2;
        AbstractC2439Xl1 abstractC2439Xl2 = c1192Ll1.P;
        boolean z = abstractC2439Xl2 instanceof InterfaceC8504ve0;
        boolean z2 = true;
        C8791wi c8791wi = this.g;
        if (!z) {
            while (!c8791wi.isEmpty() && (((C1192Ll1) c8791wi.last()).P instanceof InterfaceC8504ve0) && l(((C1192Ll1) c8791wi.last()).P.U, true, false)) {
            }
        }
        C8791wi<C1192Ll1> c8791wi2 = new C8791wi();
        boolean z3 = abstractC2439Xl1 instanceof C2647Zl1;
        Context context = this.a;
        Object obj = null;
        if (z3) {
            AbstractC2439Xl1 abstractC2439Xl3 = abstractC2439Xl2;
            do {
                abstractC2439Xl3 = abstractC2439Xl3.P;
                if (abstractC2439Xl3 != null) {
                    ListIterator listIterator = list.listIterator(list.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator.previous();
                    } while (!AbstractC2894ag3.b(((C1192Ll1) objPrevious2).P, abstractC2439Xl3));
                    C1192Ll1 c1192Ll1I = (C1192Ll1) objPrevious2;
                    if (c1192Ll1I == null) {
                        c1192Ll1I = C6718oz0.i(context, abstractC2439Xl3, bundle, g(), this.p);
                    }
                    c8791wi2.f(c1192Ll1I);
                    if ((!c8791wi.isEmpty()) && ((C1192Ll1) c8791wi.last()).P == abstractC2439Xl3) {
                        o(this, (C1192Ll1) c8791wi.last());
                    }
                }
                if (abstractC2439Xl3 == null) {
                    break;
                }
            } while (abstractC2439Xl3 != abstractC2439Xl1);
        }
        AbstractC2439Xl1 abstractC2439Xl4 = c8791wi2.isEmpty() ? abstractC2439Xl2 : ((C1192Ll1) c8791wi2.first()).P;
        while (abstractC2439Xl4 != null && d(abstractC2439Xl4.U) != abstractC2439Xl4) {
            abstractC2439Xl4 = abstractC2439Xl4.P;
            if (abstractC2439Xl4 != null) {
                Bundle bundle2 = (bundle == null || bundle.isEmpty() != z2) ? bundle : null;
                ListIterator listIterator2 = list.listIterator(list.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator2.previous();
                } while (!AbstractC2894ag3.b(((C1192Ll1) objPrevious).P, abstractC2439Xl4));
                C1192Ll1 c1192Ll1I2 = (C1192Ll1) objPrevious;
                if (c1192Ll1I2 == null) {
                    c1192Ll1I2 = C6718oz0.i(context, abstractC2439Xl4, abstractC2439Xl4.e(bundle2), g(), this.p);
                }
                c8791wi2.f(c1192Ll1I2);
            }
            z2 = true;
        }
        if (!c8791wi2.isEmpty()) {
            abstractC2439Xl2 = ((C1192Ll1) c8791wi2.first()).P;
        }
        while (!c8791wi.isEmpty() && (((C1192Ll1) c8791wi.last()).P instanceof C2647Zl1) && ((C2647Zl1) ((C1192Ll1) c8791wi.last()).P).j(abstractC2439Xl2.U, false) == null) {
            o(this, (C1192Ll1) c8791wi.last());
        }
        C1192Ll1 c1192Ll2 = (C1192Ll1) c8791wi.k();
        if (c1192Ll2 == null) {
            c1192Ll2 = (C1192Ll1) c8791wi2.k();
        }
        if (!AbstractC2894ag3.b(c1192Ll2 != null ? c1192Ll2.P : null, this.c)) {
            ListIterator listIterator3 = list.listIterator(list.size());
            while (listIterator3.hasPrevious()) {
                Object objPrevious3 = listIterator3.previous();
                if (AbstractC2894ag3.b(((C1192Ll1) objPrevious3).P, this.c)) {
                    obj = objPrevious3;
                    break;
                }
            }
            C1192Ll1 c1192Ll1I3 = (C1192Ll1) obj;
            if (c1192Ll1I3 == null) {
                C2647Zl1 c2647Zl1 = this.c;
                c1192Ll1I3 = C6718oz0.i(context, c2647Zl1, c2647Zl1.e(bundle), g(), this.p);
            }
            c8791wi2.f(c1192Ll1I3);
        }
        for (C1192Ll1 c1192Ll3 : c8791wi2) {
            Object obj2 = this.w.get(this.v.b(c1192Ll3.P.O));
            if (obj2 == null) {
                throw new IllegalStateException(NK.h(new StringBuilder("NavigatorBackStack for "), abstractC2439Xl1.O, " should already be created").toString());
            }
            ((C1503Ol1) obj2).a(c1192Ll3);
        }
        c8791wi.addAll(c8791wi2);
        c8791wi.h(c1192Ll1);
        for (C1192Ll1 c1192Ll4 : AbstractC6552oM.d0(c1192Ll1, c8791wi2)) {
            C2647Zl1 c2647Zl2 = c1192Ll4.P.P;
            if (c2647Zl2 != null) {
                h(c1192Ll4, e(c2647Zl2.U));
            }
        }
    }

    public final boolean b() {
        C8791wi c8791wi;
        while (true) {
            c8791wi = this.g;
            if (c8791wi.isEmpty() || !(((C1192Ll1) c8791wi.last()).P instanceof C2647Zl1)) {
                break;
            }
            o(this, (C1192Ll1) c8791wi.last());
        }
        C1192Ll1 c1192Ll1 = (C1192Ll1) c8791wi.m();
        ArrayList arrayList = this.B;
        if (c1192Ll1 != null) {
            arrayList.add(c1192Ll1);
        }
        this.A++;
        s();
        int i = this.A - 1;
        this.A = i;
        if (i == 0) {
            ArrayList<C1192Ll1> arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            for (C1192Ll1 c1192Ll2 : arrayList2) {
                Iterator it = this.q.iterator();
                if (it.hasNext()) {
                    AbstractC9355yo2.m(it.next());
                    AbstractC2439Xl1 abstractC2439Xl1 = c1192Ll2.P;
                    c1192Ll2.g();
                    throw null;
                }
                this.C.n(c1192Ll2);
            }
            ArrayList arrayList3 = new ArrayList(c8791wi);
            C2544Yl2 c2544Yl2 = this.h;
            c2544Yl2.getClass();
            c2544Yl2.j(null, arrayList3);
            ArrayList arrayListP = p();
            C2544Yl2 c2544Yl3 = this.i;
            c2544Yl3.getClass();
            c2544Yl3.j(null, arrayListP);
        }
        return c1192Ll1 != null;
    }

    public final boolean c(ArrayList arrayList, AbstractC2439Xl1 abstractC2439Xl1, boolean z, boolean z2) {
        String str;
        String str2;
        C4696hQ1 c4696hQ1;
        C4696hQ1 c4696hQ2 = new C4696hQ1();
        C8791wi c8791wi = new C8791wi();
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            AbstractC8274um1 abstractC8274um1 = (AbstractC8274um1) it.next();
            c4696hQ1 = new C4696hQ1();
            C1192Ll1 c1192Ll1 = (C1192Ll1) this.g.last();
            this.y = new BS(c4696hQ1, c4696hQ2, this, z2, c8791wi, 2);
            abstractC8274um1.e(c1192Ll1, z2);
            str = null;
            this.y = null;
        } while (c4696hQ1.O);
        if (z2) {
            LinkedHashMap linkedHashMap = this.m;
            if (!z) {
                C8767wd0 c8767wd0 = new C8767wd0(new C1187Lk0(2, Z42.h(abstractC2439Xl1, C0880Il1.S), new VZ0(this, 2)));
                while (c8767wd0.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((AbstractC2439Xl1) c8767wd0.next()).U);
                    C1399Nl1 c1399Nl1 = (C1399Nl1) c8791wi.k();
                    linkedHashMap.put(numValueOf, c1399Nl1 != null ? c1399Nl1.O : str);
                }
            }
            if (!c8791wi.isEmpty()) {
                C1399Nl1 c1399Nl2 = (C1399Nl1) c8791wi.first();
                C8767wd0 c8767wd1 = new C8767wd0(new C1187Lk0(2, Z42.h(d(c1399Nl2.P), C0880Il1.T), new VZ0(this, 3)));
                while (true) {
                    boolean zHasNext = c8767wd1.hasNext();
                    str2 = c1399Nl2.O;
                    if (!zHasNext) {
                        break;
                    }
                    linkedHashMap.put(Integer.valueOf(((AbstractC2439Xl1) c8767wd1.next()).U), str2);
                }
                if (linkedHashMap.values().contains(str2)) {
                    this.n.put(str2, c8791wi);
                }
            }
        }
        t();
        return c4696hQ2.O;
    }

    public final AbstractC2439Xl1 d(int i) {
        AbstractC2439Xl1 abstractC2439Xl1;
        C2647Zl1 c2647Zl1 = this.c;
        if (c2647Zl1 == null) {
            return null;
        }
        if (c2647Zl1.U == i) {
            return c2647Zl1;
        }
        C1192Ll1 c1192Ll1 = (C1192Ll1) this.g.m();
        if (c1192Ll1 == null || (abstractC2439Xl1 = c1192Ll1.P) == null) {
            abstractC2439Xl1 = this.c;
        }
        if (abstractC2439Xl1.U == i) {
            return abstractC2439Xl1;
        }
        return (abstractC2439Xl1 instanceof C2647Zl1 ? (C2647Zl1) abstractC2439Xl1 : abstractC2439Xl1.P).j(i, true);
    }

    public final C1192Ll1 e(int i) {
        Object objPrevious;
        C8791wi c8791wi = this.g;
        ListIterator<E> listIterator = c8791wi.listIterator(c8791wi.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((C1192Ll1) objPrevious).P.U != i);
        C1192Ll1 c1192Ll1 = (C1192Ll1) objPrevious;
        if (c1192Ll1 != null) {
            return c1192Ll1;
        }
        StringBuilder sbH = AbstractC6079mb1.h("No destination with ID ", i, " is on the NavController's back stack. The current destination is ");
        sbH.append(f());
        throw new IllegalArgumentException(sbH.toString().toString());
    }

    public final AbstractC2439Xl1 f() {
        C1192Ll1 c1192Ll1 = (C1192Ll1) this.g.m();
        if (c1192Ll1 != null) {
            return c1192Ll1.P;
        }
        return null;
    }

    public final EnumC3344cN0 g() {
        return this.o == null ? EnumC3344cN0.Q : this.r;
    }

    public final void h(C1192Ll1 c1192Ll1, C1192Ll1 c1192Ll2) {
        this.k.put(c1192Ll1, c1192Ll2);
        LinkedHashMap linkedHashMap = this.l;
        if (linkedHashMap.get(c1192Ll2) == null) {
            linkedHashMap.put(c1192Ll2, new AtomicInteger(0));
        }
        ((AtomicInteger) linkedHashMap.get(c1192Ll2)).incrementAndGet();
    }

    public final void i(InterfaceC0139Bi0 interfaceC0139Bi0, String str) {
        C4793hm1 c4793hm1H = AbstractC3013b73.h(interfaceC0139Bi0);
        int i = AbstractC2439Xl1.W;
        Uri uri = Uri.parse(I63.c(str));
        Object obj = null;
        C2231Vl1 c2231Vl1 = new C2231Vl1(uri, obj, obj, 0);
        C2647Zl1 c2647Zl1 = this.c;
        if (c2647Zl1 == null) {
            throw new IllegalArgumentException(("Cannot navigate to " + c2231Vl1 + ". Navigation graph has not been set for NavController " + this + '.').toString());
        }
        C2335Wl1 c2335Wl1F = c2647Zl1.f(c2231Vl1);
        if (c2335Wl1F == null) {
            throw new IllegalArgumentException("Navigation destination that matches request " + c2231Vl1 + " cannot be found in the navigation graph " + this.c);
        }
        AbstractC2439Xl1 abstractC2439Xl1 = c2335Wl1F.O;
        Bundle bundleE = abstractC2439Xl1.e(c2335Wl1F.P);
        if (bundleE == null) {
            bundleE = new Bundle();
        }
        Intent intent = new Intent();
        intent.setDataAndType(uri, null);
        intent.setAction(null);
        bundleE.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
        j(abstractC2439Xl1, bundleE, c4793hm1H);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ac  */
    public final void j(AbstractC2439Xl1 abstractC2439Xl1, Bundle bundle, C4793hm1 c4793hm1) {
        boolean z;
        LinkedHashMap linkedHashMap;
        boolean z2;
        boolean z3;
        int i;
        AbstractC2439Xl1 abstractC2439Xl2;
        int iNextIndex;
        int iNextIndex2;
        boolean zL;
        LinkedHashMap linkedHashMap2 = this.w;
        Iterator it = linkedHashMap2.values().iterator();
        while (it.hasNext()) {
            ((C1503Ol1) it.next()).d = true;
        }
        C4696hQ1 c4696hQ1 = new C4696hQ1();
        if (c4793hm1 != null) {
            String str = c4793hm1.j;
            boolean z4 = c4793hm1.e;
            boolean z5 = c4793hm1.d;
            if (str != null) {
                zL = m(str, z5, z4);
            } else {
                int i2 = c4793hm1.c;
                if (i2 != -1) {
                    zL = l(i2, z5, z4);
                } else {
                    z = false;
                }
            }
            z = zL;
        } else {
            z = false;
        }
        Bundle bundleE = abstractC2439Xl1.e(bundle);
        if (c4793hm1 != null && c4793hm1.b && this.m.containsKey(Integer.valueOf(abstractC2439Xl1.U))) {
            c4696hQ1.O = q(abstractC2439Xl1.U, bundleE, c4793hm1);
            linkedHashMap = linkedHashMap2;
            z2 = z;
            z3 = false;
        } else {
            C8542vm1 c8542vm1 = this.v;
            if (c4793hm1 == null || !c4793hm1.a) {
                linkedHashMap = linkedHashMap2;
                z2 = z;
                z3 = false;
            } else {
                C8791wi c8791wi = this.g;
                C1192Ll1 c1192Ll1 = (C1192Ll1) c8791wi.m();
                if (abstractC2439Xl1 instanceof C2647Zl1) {
                    int i3 = C2647Zl1.b0;
                    i = L63.b((C2647Zl1) abstractC2439Xl1).U;
                } else {
                    i = abstractC2439Xl1.U;
                }
                if (c1192Ll1 == null || (abstractC2439Xl2 = c1192Ll1.P) == null || i != abstractC2439Xl2.U) {
                    linkedHashMap = linkedHashMap2;
                    z2 = z;
                    z3 = false;
                } else {
                    C8791wi<C1192Ll1> c8791wi2 = new C8791wi();
                    ListIterator listIterator = c8791wi.listIterator(c8791wi.d());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            if (((C1192Ll1) listIterator.previous()).P == abstractC2439Xl1) {
                                iNextIndex = listIterator.nextIndex();
                                break;
                            }
                        } else {
                            iNextIndex = -1;
                            break;
                        }
                    }
                    while (AbstractC6820pM.f(c8791wi) >= iNextIndex) {
                        C1192Ll1 c1192Ll2 = (C1192Ll1) c8791wi.p();
                        r(c1192Ll2);
                        C1192Ll1 c1192Ll3 = new C1192Ll1(c1192Ll2.O, c1192Ll2.P, c1192Ll2.P.e(bundle), c1192Ll2.R, c1192Ll2.S, c1192Ll2.T, c1192Ll2.U);
                        c1192Ll3.R = c1192Ll2.R;
                        c1192Ll3.h(c1192Ll2.Y);
                        c8791wi2.f(c1192Ll3);
                        iNextIndex = iNextIndex;
                        z = z;
                        linkedHashMap2 = linkedHashMap2;
                    }
                    linkedHashMap = linkedHashMap2;
                    z2 = z;
                    for (C1192Ll1 c1192Ll4 : c8791wi2) {
                        C2647Zl1 c2647Zl1 = c1192Ll4.P.P;
                        if (c2647Zl1 != null) {
                            h(c1192Ll4, e(c2647Zl1.U));
                        }
                        c8791wi.h(c1192Ll4);
                    }
                    for (C1192Ll1 c1192Ll5 : c8791wi2) {
                        AbstractC8274um1 abstractC8274um1B = c8542vm1.b(c1192Ll5.P.O);
                        AbstractC2439Xl1 abstractC2439Xl3 = c1192Ll5.P;
                        if (!(abstractC2439Xl3 instanceof AbstractC2439Xl1)) {
                            abstractC2439Xl3 = null;
                        }
                        if (abstractC2439Xl3 != null) {
                            abstractC8274um1B.c(abstractC2439Xl3);
                            C1503Ol1 c1503Ol1B = abstractC8274um1B.b();
                            ReentrantLock reentrantLock = c1503Ol1B.a;
                            reentrantLock.lock();
                            try {
                                ArrayList arrayList = new ArrayList((Collection) c1503Ol1B.e.O.getValue());
                                ListIterator listIterator2 = arrayList.listIterator(arrayList.size());
                                while (true) {
                                    if (listIterator2.hasPrevious()) {
                                        if (AbstractC2894ag3.b(((C1192Ll1) listIterator2.previous()).T, c1192Ll5.T)) {
                                            iNextIndex2 = listIterator2.nextIndex();
                                            break;
                                        }
                                    } else {
                                        iNextIndex2 = -1;
                                        break;
                                    }
                                }
                                arrayList.set(iNextIndex2, c1192Ll5);
                                C2544Yl2 c2544Yl2 = c1503Ol1B.b;
                                c2544Yl2.getClass();
                                c2544Yl2.j(null, arrayList);
                                reentrantLock.unlock();
                            } catch (Throwable th) {
                                reentrantLock.unlock();
                                throw th;
                            }
                        }
                    }
                    z3 = true;
                }
            }
            if (!z3) {
                C1192Ll1 c1192Ll1I = C6718oz0.i(this.a, abstractC2439Xl1, bundleE, g(), this.p);
                AbstractC8274um1 abstractC8274um1B2 = c8542vm1.b(abstractC2439Xl1.O);
                List listSingletonList = Collections.singletonList(c1192Ll1I);
                this.x = new C5670l4(c4696hQ1, this, abstractC2439Xl1, bundleE, 22);
                abstractC8274um1B2.d(listSingletonList, c4793hm1);
                this.x = null;
            }
        }
        t();
        Iterator it2 = linkedHashMap.values().iterator();
        while (it2.hasNext()) {
            ((C1503Ol1) it2.next()).d = false;
        }
        if (z2 || c4696hQ1.O || z3) {
            b();
        } else {
            s();
        }
    }

    public final boolean k() {
        return !this.g.isEmpty() && l(f().U, true, false) && b();
    }

    public final boolean l(int i, boolean z, boolean z2) {
        AbstractC2439Xl1 abstractC2439Xl1;
        C8791wi c8791wi = this.g;
        if (c8791wi.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = AbstractC6552oM.e0(c8791wi).iterator();
        do {
            if (!it.hasNext()) {
                abstractC2439Xl1 = null;
                break;
            }
            abstractC2439Xl1 = ((C1192Ll1) it.next()).P;
            AbstractC8274um1 abstractC8274um1B = this.v.b(abstractC2439Xl1.O);
            if (z || abstractC2439Xl1.U != i) {
                arrayList.add(abstractC8274um1B);
            }
        } while (abstractC2439Xl1.U != i);
        if (abstractC2439Xl1 != null) {
            return c(arrayList, abstractC2439Xl1, z, z2);
        }
        int i2 = AbstractC2439Xl1.W;
        I63.d(this.a, i);
        return false;
    }

    public final boolean m(String str, boolean z, boolean z2) {
        Object objPrevious;
        boolean z3;
        C8791wi c8791wi = this.g;
        if (c8791wi.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = c8791wi.listIterator(c8791wi.d());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            C1192Ll1 c1192Ll1 = (C1192Ll1) objPrevious;
            AbstractC2439Xl1 abstractC2439Xl1 = c1192Ll1.P;
            Bundle bundleG = c1192Ll1.g();
            z3 = true;
            if (!AbstractC2894ag3.b(abstractC2439Xl1.V, str)) {
                C2335Wl1 c2335Wl1H = abstractC2439Xl1.h(str);
                if (!abstractC2439Xl1.equals(c2335Wl1H != null ? c2335Wl1H.O : null)) {
                    z3 = false;
                    break;
                }
                if (bundleG != null) {
                    Bundle bundle = c2335Wl1H.P;
                    if (bundle != null) {
                        for (String str2 : bundle.keySet()) {
                            if (bundleG.containsKey(str2)) {
                                AbstractC9355yo2.m(c2335Wl1H.O.T.get(str2));
                                if (!AbstractC2894ag3.b(null, null)) {
                                }
                            }
                        }
                    }
                } else {
                    c2335Wl1H.getClass();
                }
                z3 = false;
                break;
            }
            if (z || !z3) {
                arrayList.add(this.v.b(c1192Ll1.P.O));
            }
        } while (!z3);
        C1192Ll1 c1192Ll2 = (C1192Ll1) objPrevious;
        AbstractC2439Xl1 abstractC2439Xl2 = c1192Ll2 != null ? c1192Ll2.P : null;
        if (abstractC2439Xl2 == null) {
            return false;
        }
        return c(arrayList, abstractC2439Xl2, z, z2);
    }

    public final void n(C1192Ll1 c1192Ll1, boolean z, C8791wi c8791wi) {
        C1711Ql1 c1711Ql1;
        C4145fM2 c4145fM2;
        ZN1 zn1;
        Set set;
        C8791wi c8791wi2 = this.g;
        C1192Ll1 c1192Ll2 = (C1192Ll1) c8791wi2.last();
        if (!AbstractC2894ag3.b(c1192Ll2, c1192Ll1)) {
            throw new IllegalStateException(("Attempted to pop " + c1192Ll1.P + ", which is not the top of the back stack (" + c1192Ll2.P + ')').toString());
        }
        c8791wi2.p();
        C1503Ol1 c1503Ol1 = (C1503Ol1) this.w.get(this.v.b(c1192Ll2.P.O));
        boolean z2 = true;
        if ((c1503Ol1 == null || (zn1 = c1503Ol1.f) == null || (set = (Set) zn1.O.getValue()) == null || !set.contains(c1192Ll2)) && !this.l.containsKey(c1192Ll2)) {
            z2 = false;
        }
        EnumC3344cN0 enumC3344cN0 = c1192Ll2.V.d;
        EnumC3344cN0 enumC3344cN1 = EnumC3344cN0.Q;
        if (enumC3344cN0.a(enumC3344cN1)) {
            if (z) {
                c1192Ll2.h(enumC3344cN1);
                c8791wi.f(new C1399Nl1(c1192Ll2));
            }
            if (z2) {
                c1192Ll2.h(enumC3344cN1);
            } else {
                c1192Ll2.h(EnumC3344cN0.O);
                r(c1192Ll2);
            }
        }
        if (z || z2 || (c1711Ql1 = this.p) == null || (c4145fM2 = (C4145fM2) c1711Ql1.b.remove(c1192Ll2.T)) == null) {
            return;
        }
        c4145fM2.a();
    }

    public final ArrayList p() {
        EnumC3344cN0 enumC3344cN0;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.w.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            enumC3344cN0 = EnumC3344cN0.R;
            if (!zHasNext) {
                break;
            }
            Iterable iterable = (Iterable) ((C1503Ol1) it.next()).f.O.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                C1192Ll1 c1192Ll1 = (C1192Ll1) obj;
                if (!arrayList.contains(c1192Ll1) && !c1192Ll1.Y.a(enumC3344cN0)) {
                    arrayList2.add(obj);
                }
            }
            AbstractC8159uM.u(arrayList2, arrayList);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : this.g) {
            C1192Ll1 c1192Ll2 = (C1192Ll1) obj2;
            if (!arrayList.contains(c1192Ll2) && c1192Ll2.Y.a(enumC3344cN0)) {
                arrayList3.add(obj2);
            }
        }
        AbstractC8159uM.u(arrayList3, arrayList);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!(((C1192Ll1) obj3).P instanceof C2647Zl1)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public final boolean q(int i, Bundle bundle, C4793hm1 c4793hm1) {
        AbstractC2439Xl1 abstractC2439Xl1;
        C1192Ll1 c1192Ll1;
        AbstractC2439Xl1 abstractC2439Xl2;
        Bundle bundle2;
        LinkedHashMap linkedHashMap = this.m;
        if (!linkedHashMap.containsKey(Integer.valueOf(i))) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i));
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            if (AbstractC2894ag3.b((String) it.next(), str)) {
                it.remove();
            }
        }
        C8791wi<C1399Nl1> c8791wi = (C8791wi) ZF2.c(this.n).remove(str);
        ArrayList arrayList = new ArrayList();
        C1192Ll1 c1192Ll2 = (C1192Ll1) this.g.m();
        if ((c1192Ll2 == null || (abstractC2439Xl1 = c1192Ll2.P) == null) && (abstractC2439Xl1 = this.c) == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()".toString());
        }
        if (c8791wi != null) {
            for (C1399Nl1 c1399Nl1 : c8791wi) {
                int i2 = c1399Nl1.P;
                AbstractC2439Xl1 abstractC2439Xl1J = abstractC2439Xl1.U == i2 ? abstractC2439Xl1 : (abstractC2439Xl1 instanceof C2647Zl1 ? (C2647Zl1) abstractC2439Xl1 : abstractC2439Xl1.P).j(i2, true);
                Context context = this.a;
                if (abstractC2439Xl1J == null) {
                    int i3 = AbstractC2439Xl1.W;
                    throw new IllegalStateException(("Restore State failed: destination " + I63.d(context, c1399Nl1.P) + " cannot be found from the current destination " + abstractC2439Xl1).toString());
                }
                EnumC3344cN0 enumC3344cN0G = g();
                C1711Ql1 c1711Ql1 = this.p;
                Bundle bundle3 = c1399Nl1.Q;
                if (bundle3 != null) {
                    bundle3.setClassLoader(context.getClassLoader());
                    bundle2 = bundle3;
                } else {
                    bundle2 = null;
                }
                arrayList.add(new C1192Ll1(context, abstractC2439Xl1J, bundle2, enumC3344cN0G, c1711Ql1, c1399Nl1.O, c1399Nl1.R));
                abstractC2439Xl1 = abstractC2439Xl1J;
            }
        }
        ArrayList<List> arrayList2 = new ArrayList();
        ArrayList<C1192Ll1> arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (!(((C1192Ll1) obj).P instanceof C2647Zl1)) {
                arrayList3.add(obj);
            }
        }
        for (C1192Ll1 c1192Ll3 : arrayList3) {
            List list = (List) AbstractC6552oM.S(arrayList2);
            if (AbstractC2894ag3.b((list == null || (c1192Ll1 = (C1192Ll1) AbstractC6552oM.R(list)) == null || (abstractC2439Xl2 = c1192Ll1.P) == null) ? null : abstractC2439Xl2.O, c1192Ll3.P.O)) {
                list.add(c1192Ll3);
            } else {
                arrayList2.add(AbstractC6820pM.k(c1192Ll3));
            }
        }
        C4696hQ1 c4696hQ1 = new C4696hQ1();
        for (List list2 : arrayList2) {
            AbstractC8274um1 abstractC8274um1B = this.v.b(((C1192Ll1) AbstractC6552oM.I(list2)).P.O);
            this.x = new Q2(c4696hQ1, arrayList, new C5230jQ1(), this, bundle, 10);
            abstractC8274um1B.d(list2, c4793hm1);
            this.x = null;
        }
        return c4696hQ1.O;
    }

    public final void r(C1192Ll1 c1192Ll1) {
        C1192Ll1 c1192Ll2 = (C1192Ll1) this.k.remove(c1192Ll1);
        if (c1192Ll2 == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.l;
        AtomicInteger atomicInteger = (AtomicInteger) linkedHashMap.get(c1192Ll2);
        Integer numValueOf = atomicInteger != null ? Integer.valueOf(atomicInteger.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            C1503Ol1 c1503Ol1 = (C1503Ol1) this.w.get(this.v.b(c1192Ll2.P.O));
            if (c1503Ol1 != null) {
                c1503Ol1.b(c1192Ll2);
            }
            linkedHashMap.remove(c1192Ll2);
        }
    }

    public final void s() {
        AtomicInteger atomicInteger;
        ZN1 zn1;
        Set set;
        ArrayList<C1192Ll1> arrayList = new ArrayList(this.g);
        if (arrayList.isEmpty()) {
            return;
        }
        AbstractC2439Xl1 abstractC2439Xl1 = ((C1192Ll1) AbstractC6552oM.R(arrayList)).P;
        ArrayList arrayList2 = new ArrayList();
        if (abstractC2439Xl1 instanceof InterfaceC8504ve0) {
            Iterator it = AbstractC6552oM.e0(arrayList).iterator();
            while (it.hasNext()) {
                AbstractC2439Xl1 abstractC2439Xl2 = ((C1192Ll1) it.next()).P;
                arrayList2.add(abstractC2439Xl2);
                if (!(abstractC2439Xl2 instanceof InterfaceC8504ve0) && !(abstractC2439Xl2 instanceof C2647Zl1)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (C1192Ll1 c1192Ll1 : AbstractC6552oM.e0(arrayList)) {
            EnumC3344cN0 enumC3344cN0 = c1192Ll1.Y;
            AbstractC2439Xl1 abstractC2439Xl3 = c1192Ll1.P;
            EnumC3344cN0 enumC3344cN1 = EnumC3344cN0.S;
            EnumC3344cN0 enumC3344cN2 = EnumC3344cN0.R;
            if (abstractC2439Xl1 != null && abstractC2439Xl3.U == abstractC2439Xl1.U) {
                if (enumC3344cN0 != enumC3344cN1) {
                    C1503Ol1 c1503Ol1 = (C1503Ol1) this.w.get(this.v.b(abstractC2439Xl3.O));
                    if (AbstractC2894ag3.b((c1503Ol1 == null || (zn1 = c1503Ol1.f) == null || (set = (Set) zn1.O.getValue()) == null) ? null : Boolean.valueOf(set.contains(c1192Ll1)), Boolean.TRUE) || ((atomicInteger = (AtomicInteger) this.l.get(c1192Ll1)) != null && atomicInteger.get() == 0)) {
                        map.put(c1192Ll1, enumC3344cN2);
                    } else {
                        map.put(c1192Ll1, enumC3344cN1);
                    }
                }
                AbstractC2439Xl1 abstractC2439Xl4 = (AbstractC2439Xl1) AbstractC6552oM.K(arrayList2);
                if (abstractC2439Xl4 != null && abstractC2439Xl4.U == abstractC2439Xl3.U) {
                    AbstractC8159uM.x(arrayList2);
                }
                abstractC2439Xl1 = abstractC2439Xl1.P;
            } else if ((!arrayList2.isEmpty()) && abstractC2439Xl3.U == ((AbstractC2439Xl1) AbstractC6552oM.I(arrayList2)).U) {
                AbstractC2439Xl1 abstractC2439Xl5 = (AbstractC2439Xl1) AbstractC8159uM.x(arrayList2);
                if (enumC3344cN0 == enumC3344cN1) {
                    c1192Ll1.h(enumC3344cN2);
                } else if (enumC3344cN0 != enumC3344cN2) {
                    map.put(c1192Ll1, enumC3344cN2);
                }
                C2647Zl1 c2647Zl1 = abstractC2439Xl5.P;
                if (c2647Zl1 != null && !arrayList2.contains(c2647Zl1)) {
                    arrayList2.add(c2647Zl1);
                }
            } else {
                c1192Ll1.h(EnumC3344cN0.Q);
            }
        }
        for (C1192Ll1 c1192Ll2 : arrayList) {
            EnumC3344cN0 enumC3344cN3 = (EnumC3344cN0) map.get(c1192Ll2);
            if (enumC3344cN3 != null) {
                c1192Ll2.h(enumC3344cN3);
            } else {
                c1192Ll2.i();
            }
        }
    }

    public final void t() {
        int i;
        boolean z = false;
        if (this.u) {
            C8791wi c8791wi = this.g;
            if ((c8791wi instanceof Collection) && c8791wi.isEmpty()) {
                i = 0;
            } else {
                Iterator it = c8791wi.iterator();
                i = 0;
                while (it.hasNext()) {
                    if ((!(((C1192Ll1) it.next()).P instanceof C2647Zl1)) && (i = i + 1) < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
            }
            if (i > 1) {
                z = true;
            }
        }
        C5537ka0 c5537ka0 = this.t;
        c5537ka0.a = z;
        InterfaceC0035Ai0 interfaceC0035Ai0 = c5537ka0.c;
        if (interfaceC0035Ai0 != null) {
            interfaceC0035Ai0.a();
        }
    }
}
