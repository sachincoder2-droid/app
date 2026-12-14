package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class HO1 extends AbstractC8175uQ {
    public static final C2544Yl2 v = U63.a(MB1.R);
    public static final AtomicReference w = new AtomicReference(Boolean.FALSE);
    public final C1841Rs a;
    public final Object b;
    public SD0 c;
    public Throwable d;
    public final ArrayList e;
    public List f;
    public C5319jk1 g;
    public final C8266uk1 h;
    public final ArrayList i;
    public final ArrayList j;
    public final LinkedHashMap k;
    public final LinkedHashMap l;
    public ArrayList m;
    public Set n;
    public InterfaceC2077Tz o;
    public C1563Pa1 p;
    public boolean q;
    public final C2544Yl2 r;
    public final XD0 s;
    public final PU t;
    public final C6718oz0 u;

    public HO1(PU pu) {
        C1841Rs c1841Rs = new C1841Rs(new C4956iO1(this, 1));
        this.a = c1841Rs;
        this.b = new Object();
        this.e = new ArrayList();
        this.g = new C5319jk1();
        this.h = new C8266uk1(new C8979xQ[16]);
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.r = U63.a(CO1.Q);
        XD0 xd0 = new XD0((SD0) pu.N(Rg3.X));
        xd0.U(new C8006tm1(this, 13));
        this.s = xd0;
        this.t = pu.H(c1841Rs).H(xd0);
        this.u = new C6718oz0();
    }

    public static /* synthetic */ void C(HO1 ho1, Exception exc, boolean z, int i) throws Exception {
        if ((i & 4) != 0) {
            z = false;
        }
        ho1.B(exc, null, z);
    }

    public static final C8979xQ q(HO1 ho1, C8979xQ c8979xQ, C5319jk1 c5319jk1) {
        C5855lk1 c5855lk1B;
        ho1.getClass();
        if (c8979xQ.g0.E || c8979xQ.h0) {
            return null;
        }
        Set set = ho1.n;
        if (set != null && set.contains(c8979xQ)) {
            return null;
        }
        C8006tm1 c8006tm1 = new C8006tm1(c8979xQ, 14);
        C5891lt1 c5891lt1 = new C5891lt1(10, c8979xQ, c5319jk1);
        AbstractC0133Bg2 abstractC0133Bg2K = AbstractC0757Hg2.k();
        C5855lk1 c5855lk1 = abstractC0133Bg2K instanceof C5855lk1 ? (C5855lk1) abstractC0133Bg2K : null;
        if (c5855lk1 == null || (c5855lk1B = c5855lk1.B(c8006tm1, c5891lt1)) == null) {
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
        }
        try {
            AbstractC0133Bg2 abstractC0133Bg2J = c5855lk1B.j();
            if (c5319jk1 != null) {
                try {
                    if (c5319jk1.h()) {
                        C5806la1 c5806la1 = new C5806la1(25, c5319jk1, c8979xQ);
                        C7639sQ c7639sQ = c8979xQ.g0;
                        if (!(!c7639sQ.E)) {
                            AbstractC5255jW2.c("Preparing a composition while composing is not supported");
                            throw null;
                        }
                        c7639sQ.E = true;
                        try {
                            c5806la1.a();
                            c7639sQ.E = false;
                        } catch (Throwable th) {
                            c7639sQ.E = false;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    AbstractC0133Bg2.p(abstractC0133Bg2J);
                    throw th2;
                }
            }
            boolean zW = c8979xQ.w();
            AbstractC0133Bg2.p(abstractC0133Bg2J);
            s(c5855lk1B);
            if (!zW) {
                c8979xQ = null;
            }
            return c8979xQ;
        } catch (Throwable th3) {
            s(c5855lk1B);
            throw th3;
        }
    }

    public static final boolean r(HO1 ho1) {
        boolean z;
        List listX;
        synchronized (ho1.b) {
            z = true;
            if (!ho1.g.g()) {
                FY1 fy1 = new FY1(ho1.g);
                ho1.g = new C5319jk1();
                synchronized (ho1.b) {
                    listX = ho1.x();
                }
                try {
                    int size = listX.size();
                    for (int i = 0; i < size; i++) {
                        ((C8979xQ) listX.get(i)).y(fy1);
                        if (((CO1) ho1.r.getValue()).compareTo(CO1.P) <= 0) {
                            break;
                        }
                    }
                    synchronized (ho1.b) {
                        ho1.g = new C5319jk1();
                    }
                    synchronized (ho1.b) {
                        if (ho1.u() != null) {
                            throw new IllegalStateException("called outside of runRecomposeAndApplyChanges".toString());
                        }
                        if (!ho1.h.m() && !ho1.v()) {
                            z = false;
                        }
                    }
                } catch (Throwable th) {
                    synchronized (ho1.b) {
                        C5319jk1 c5319jk1 = ho1.g;
                        int i2 = c5319jk1.d;
                        Iterator it = fy1.iterator();
                        while (true) {
                            Y42 y42 = (Y42) it;
                            if (!y42.hasNext()) {
                                throw th;
                            }
                            Object next = y42.next();
                            c5319jk1.b[c5319jk1.d(next)] = next;
                        }
                    }
                }
            } else if (!ho1.h.m() && !ho1.v()) {
                z = false;
            }
        }
        return z;
    }

    public static void s(C5855lk1 c5855lk1) {
        try {
            if (c5855lk1.v() instanceof C0237Cg2) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.".toString());
            }
            c5855lk1.c();
        } catch (Throwable th) {
            c5855lk1.c();
            throw th;
        }
    }

    public static final void z(ArrayList arrayList, HO1 ho1, C8979xQ c8979xQ) {
        arrayList.clear();
        synchronized (ho1.b) {
            Iterator it = ho1.j.iterator();
            while (it.hasNext()) {
                AbstractC3442cj1 abstractC3442cj1 = (AbstractC3442cj1) it.next();
                abstractC3442cj1.getClass();
                if (AbstractC2894ag3.b(null, c8979xQ)) {
                    arrayList.add(abstractC3442cj1);
                    it.remove();
                }
            }
        }
    }

    public final List A(List list, C5319jk1 c5319jk1) {
        C5855lk1 c5855lk1B;
        ArrayList arrayList;
        Object obj;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = list.get(i);
            ((AbstractC3442cj1) obj2).getClass();
            Object arrayList2 = map.get(null);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(null, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj2);
        }
        for (Map.Entry entry : map.entrySet()) {
            C8979xQ c8979xQ = (C8979xQ) entry.getKey();
            List list2 = (List) entry.getValue();
            AbstractC5255jW2.l(!c8979xQ.g0.E);
            C8006tm1 c8006tm1 = new C8006tm1(c8979xQ, 14);
            C5891lt1 c5891lt1 = new C5891lt1(10, c8979xQ, c5319jk1);
            AbstractC0133Bg2 abstractC0133Bg2K = AbstractC0757Hg2.k();
            C5855lk1 c5855lk1 = abstractC0133Bg2K instanceof C5855lk1 ? (C5855lk1) abstractC0133Bg2K : null;
            if (c5855lk1 == null || (c5855lk1B = c5855lk1.B(c8006tm1, c5891lt1)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
            }
            try {
                AbstractC0133Bg2 abstractC0133Bg2J = c5855lk1B.j();
                try {
                    synchronized (this.b) {
                        arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            AbstractC3442cj1 abstractC3442cj1 = (AbstractC3442cj1) list2.get(i2);
                            LinkedHashMap linkedHashMap = this.k;
                            abstractC3442cj1.getClass();
                            List list3 = (List) linkedHashMap.get(null);
                            if (list3 != null) {
                                Object objX = AbstractC8159uM.x(list3);
                                if (list3.isEmpty()) {
                                    linkedHashMap.remove(null);
                                }
                                obj = objX;
                            } else {
                                obj = null;
                            }
                            arrayList.add(new C5911ly1(abstractC3442cj1, obj));
                        }
                    }
                    int size3 = arrayList.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        if (((C5911ly1) arrayList.get(i3)).P != null) {
                            int size4 = arrayList.size();
                            for (int i4 = 0; i4 < size4; i4++) {
                                if (((C5911ly1) arrayList.get(i4)).P == null) {
                                    ArrayList arrayList3 = new ArrayList(arrayList.size());
                                    int size5 = arrayList.size();
                                    for (int i5 = 0; i5 < size5; i5++) {
                                        C5911ly1 c5911ly1 = (C5911ly1) arrayList.get(i5);
                                        if (c5911ly1.P == null) {
                                        }
                                    }
                                    synchronized (this.b) {
                                        AbstractC8159uM.u(arrayList3, this.j);
                                    }
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size6 = arrayList.size();
                                    for (int i6 = 0; i6 < size6; i6++) {
                                        Object obj3 = arrayList.get(i6);
                                        if (((C5911ly1) obj3).P != null) {
                                            arrayList4.add(obj3);
                                        }
                                    }
                                    arrayList = arrayList4;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    c8979xQ.p(arrayList);
                    AbstractC0133Bg2.p(abstractC0133Bg2J);
                    s(c5855lk1B);
                } catch (Throwable th) {
                    AbstractC0133Bg2.p(abstractC0133Bg2J);
                    throw th;
                }
            } catch (Throwable th2) {
                s(c5855lk1B);
                throw th2;
            }
        }
        return AbstractC6552oM.q0(map.keySet());
    }

    public final void B(Exception exc, C8979xQ c8979xQ, boolean z) throws Exception {
        int i = 6;
        if (!((Boolean) w.get()).booleanValue() || (exc instanceof C3088bQ)) {
            synchronized (this.b) {
                C1563Pa1 c1563Pa1 = this.p;
                if (c1563Pa1 != null) {
                    throw ((Exception) c1563Pa1.P);
                }
                this.p = new C1563Pa1(exc, i);
            }
            throw exc;
        }
        synchronized (this.b) {
            try {
                int i2 = T2.b;
                this.i.clear();
                this.h.h();
                this.g = new C5319jk1();
                this.j.clear();
                this.k.clear();
                this.l.clear();
                this.p = new C1563Pa1(exc, i);
                if (c8979xQ != null) {
                    D(c8979xQ);
                }
                u();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void D(C8979xQ c8979xQ) {
        ArrayList arrayList = this.m;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.m = arrayList;
        }
        if (!arrayList.contains(c8979xQ)) {
            arrayList.add(c8979xQ);
        }
        this.e.remove(c8979xQ);
        this.f = null;
    }

    @Override // defpackage.AbstractC8175uQ
    public final void a(C8979xQ c8979xQ, JN jn) throws Exception {
        C5855lk1 c5855lk1B;
        boolean z = c8979xQ.g0.E;
        try {
            C8006tm1 c8006tm1 = new C8006tm1(c8979xQ, 14);
            C5891lt1 c5891lt1 = new C5891lt1(10, c8979xQ, (Object) null);
            AbstractC0133Bg2 abstractC0133Bg2K = AbstractC0757Hg2.k();
            C5855lk1 c5855lk1 = abstractC0133Bg2K instanceof C5855lk1 ? (C5855lk1) abstractC0133Bg2K : null;
            if (c5855lk1 == null || (c5855lk1B = c5855lk1.B(c8006tm1, c5891lt1)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
            }
            try {
                AbstractC0133Bg2 abstractC0133Bg2J = c5855lk1B.j();
                try {
                    c8979xQ.k(jn);
                    AbstractC0133Bg2.p(abstractC0133Bg2J);
                    s(c5855lk1B);
                    if (!z) {
                        AbstractC0757Hg2.k().m();
                    }
                    synchronized (this.b) {
                        if (((CO1) this.r.getValue()).compareTo(CO1.P) > 0 && !x().contains(c8979xQ)) {
                            this.e.add(c8979xQ);
                            this.f = null;
                        }
                    }
                    try {
                        y(c8979xQ);
                        try {
                            c8979xQ.f();
                            c8979xQ.h();
                            if (z) {
                                return;
                            }
                            AbstractC0757Hg2.k().m();
                        } catch (Exception e) {
                            C(this, e, false, 6);
                        }
                    } catch (Exception e2) {
                        B(e2, c8979xQ, true);
                    }
                } catch (Throwable th) {
                    AbstractC0133Bg2.p(abstractC0133Bg2J);
                    throw th;
                }
            } catch (Throwable th2) {
                s(c5855lk1B);
                throw th2;
            }
        } catch (Exception e3) {
            B(e3, c8979xQ, true);
        }
    }

    @Override // defpackage.AbstractC8175uQ
    public final boolean c() {
        return ((Boolean) w.get()).booleanValue();
    }

    @Override // defpackage.AbstractC8175uQ
    public final boolean d() {
        return false;
    }

    @Override // defpackage.AbstractC8175uQ
    public final boolean e() {
        return false;
    }

    @Override // defpackage.AbstractC8175uQ
    public final int g() {
        return 1000;
    }

    @Override // defpackage.AbstractC8175uQ
    public final PU h() {
        return this.t;
    }

    @Override // defpackage.AbstractC8175uQ
    public final void i(C8979xQ c8979xQ) {
        InterfaceC2077Tz interfaceC2077TzU;
        synchronized (this.b) {
            if (this.h.i(c8979xQ)) {
                interfaceC2077TzU = null;
            } else {
                this.h.c(c8979xQ);
                interfaceC2077TzU = u();
            }
        }
        if (interfaceC2077TzU != null) {
            interfaceC2077TzU.l(UG2.a);
        }
    }

    @Override // defpackage.AbstractC8175uQ
    public final AbstractC3175bj1 j(AbstractC3442cj1 abstractC3442cj1) {
        AbstractC3175bj1 abstractC3175bj1;
        synchronized (this.b) {
            abstractC3175bj1 = (AbstractC3175bj1) this.l.remove(abstractC3442cj1);
        }
        return abstractC3175bj1;
    }

    @Override // defpackage.AbstractC8175uQ
    public final void k(Set set) {
    }

    @Override // defpackage.AbstractC8175uQ
    public final void m(C8979xQ c8979xQ) {
        synchronized (this.b) {
            try {
                Set linkedHashSet = this.n;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.n = linkedHashSet;
                }
                linkedHashSet.add(c8979xQ);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.AbstractC8175uQ
    public final void p(C8979xQ c8979xQ) {
        synchronized (this.b) {
            this.e.remove(c8979xQ);
            this.f = null;
            this.h.n(c8979xQ);
            this.i.remove(c8979xQ);
        }
    }

    public final void t() {
        synchronized (this.b) {
            if (((CO1) this.r.getValue()).compareTo(CO1.S) >= 0) {
                C2544Yl2 c2544Yl2 = this.r;
                CO1 co1 = CO1.P;
                c2544Yl2.getClass();
                c2544Yl2.j(null, co1);
            }
        }
        this.s.g(null);
    }

    public final InterfaceC2077Tz u() {
        C2544Yl2 c2544Yl2 = this.r;
        int iCompareTo = ((CO1) c2544Yl2.getValue()).compareTo(CO1.P);
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.i;
        C8266uk1 c8266uk1 = this.h;
        if (iCompareTo <= 0) {
            this.e.clear();
            this.f = Q50.O;
            this.g = new C5319jk1();
            c8266uk1.h();
            arrayList2.clear();
            arrayList.clear();
            this.m = null;
            InterfaceC2077Tz interfaceC2077Tz = this.o;
            if (interfaceC2077Tz != null) {
                interfaceC2077Tz.o(null);
            }
            this.o = null;
            this.p = null;
            return null;
        }
        C1563Pa1 c1563Pa1 = this.p;
        CO1 co1 = CO1.T;
        CO1 co2 = CO1.Q;
        if (c1563Pa1 == null) {
            if (this.c == null) {
                this.g = new C5319jk1();
                c8266uk1.h();
                if (v()) {
                    co2 = CO1.R;
                }
            } else {
                co2 = (c8266uk1.m() || this.g.h() || (arrayList2.isEmpty() ^ true) || (arrayList.isEmpty() ^ true) || v()) ? co1 : CO1.S;
            }
        }
        c2544Yl2.getClass();
        c2544Yl2.j(null, co2);
        if (co2 != co1) {
            return null;
        }
        InterfaceC2077Tz interfaceC2077Tz2 = this.o;
        this.o = null;
        return interfaceC2077Tz2;
    }

    public final boolean v() {
        return (this.q || this.a.T.get() == 0) ? false : true;
    }

    public final boolean w() {
        boolean z;
        synchronized (this.b) {
            z = this.g.h() || this.h.m() || v();
        }
        return z;
    }

    public final List x() {
        List arrayList = this.f;
        if (arrayList == null) {
            ArrayList arrayList2 = this.e;
            arrayList = arrayList2.isEmpty() ? Q50.O : new ArrayList(arrayList2);
            this.f = arrayList;
        }
        return arrayList;
    }

    public final void y(C8979xQ c8979xQ) {
        synchronized (this.b) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((AbstractC3442cj1) arrayList.get(i)).getClass();
                if (AbstractC2894ag3.b(null, c8979xQ)) {
                    ArrayList arrayList2 = new ArrayList();
                    z(arrayList2, this, c8979xQ);
                    while (!arrayList2.isEmpty()) {
                        A(arrayList2, null);
                        z(arrayList2, this, c8979xQ);
                    }
                    return;
                }
            }
        }
    }
}
