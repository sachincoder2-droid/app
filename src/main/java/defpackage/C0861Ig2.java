package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Ig2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0861Ig2 implements Set, YE0 {
    public final C3166bh2 O;
    public final /* synthetic */ int P;

    public C0861Ig2(C3166bh2 c3166bh2, int i) {
        this.P = i;
        this.O = c3166bh2;
    }

    private final boolean d(Collection collection) {
        LB1 lb1;
        int i;
        boolean z;
        AbstractC0133Bg2 abstractC0133Bg2K;
        Collection<Map.Entry> collection2 = collection;
        int iF = PU0.f(AbstractC7088qM.r(collection2, 10));
        if (iF < 16) {
            iF = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
        for (Map.Entry entry : collection2) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        C3166bh2 c3166bh2 = this.O;
        boolean z2 = false;
        do {
            synchronized (L63.a) {
                C2898ah2 c2898ah2 = (C2898ah2) AbstractC0757Hg2.i(c3166bh2.O);
                lb1 = c2898ah2.c;
                i = c2898ah2.d;
            }
            KB1 kb1G = lb1.g();
            Iterator it = c3166bh2.P.iterator();
            while (true) {
                z = true;
                if (!((C3990em2) it).hasNext()) {
                    break;
                }
                Map.Entry entry2 = (Map.Entry) ((C3990em2) it).next();
                if (!linkedHashMap.containsKey(entry2.getKey()) || !AbstractC2894ag3.b(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                    kb1G.remove(entry2.getKey());
                    z2 = true;
                }
            }
            LB1 lb1Build = kb1G.build();
            if (AbstractC2894ag3.b(lb1Build, lb1)) {
                break;
            }
            C2898ah2 c2898ah3 = c3166bh2.O;
            synchronized (AbstractC0757Hg2.b) {
                abstractC0133Bg2K = AbstractC0757Hg2.k();
                C2898ah2 c2898ah4 = (C2898ah2) AbstractC0757Hg2.w(c2898ah3, c3166bh2, abstractC0133Bg2K);
                synchronized (L63.a) {
                    int i2 = c2898ah4.d;
                    if (i2 == i) {
                        c2898ah4.c = lb1Build;
                        c2898ah4.d = i2 + 1;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC0757Hg2.n(abstractC0133Bg2K, c3166bh2);
        } while (!z);
        return z2;
    }

    private final boolean e(Collection collection) {
        LB1 lb1;
        int i;
        boolean z;
        AbstractC0133Bg2 abstractC0133Bg2K;
        Set setT0 = AbstractC6552oM.t0(collection);
        C3166bh2 c3166bh2 = this.O;
        boolean z2 = false;
        do {
            synchronized (L63.a) {
                C2898ah2 c2898ah2 = (C2898ah2) AbstractC0757Hg2.i(c3166bh2.O);
                lb1 = c2898ah2.c;
                i = c2898ah2.d;
            }
            KB1 kb1G = lb1.g();
            Iterator it = c3166bh2.P.iterator();
            while (true) {
                z = true;
                if (!((C3990em2) it).hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) ((C3990em2) it).next();
                if (!setT0.contains(entry.getKey())) {
                    kb1G.remove(entry.getKey());
                    z2 = true;
                }
            }
            LB1 lb1Build = kb1G.build();
            if (AbstractC2894ag3.b(lb1Build, lb1)) {
                break;
            }
            C2898ah2 c2898ah3 = c3166bh2.O;
            synchronized (AbstractC0757Hg2.b) {
                abstractC0133Bg2K = AbstractC0757Hg2.k();
                C2898ah2 c2898ah4 = (C2898ah2) AbstractC0757Hg2.w(c2898ah3, c3166bh2, abstractC0133Bg2K);
                synchronized (L63.a) {
                    int i2 = c2898ah4.d;
                    if (i2 == i) {
                        c2898ah4.c = lb1Build;
                        c2898ah4.d = i2 + 1;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC0757Hg2.n(abstractC0133Bg2K, c3166bh2);
        } while (!z);
        return z2;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.P) {
            case 0:
                L63.c();
                throw null;
            case 1:
                L63.c();
                throw null;
            default:
                L63.c();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.P) {
            case 0:
                L63.c();
                throw null;
            case 1:
                L63.c();
                throw null;
            default:
                L63.c();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.O.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.P) {
            case 0:
                if (!(obj instanceof Map.Entry) || ((obj instanceof TE0) && !(obj instanceof WE0))) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return AbstractC2894ag3.b(this.O.get(entry.getKey()), entry.getValue());
            case 1:
                return this.O.containsKey(obj);
            default:
                return this.O.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.P) {
            case 0:
                Collection collection2 = collection;
                if ((collection2 instanceof Collection) && collection2.isEmpty()) {
                    return true;
                }
                Iterator it = collection2.iterator();
                while (it.hasNext()) {
                    if (!contains((Map.Entry) it.next())) {
                        return false;
                    }
                }
                return true;
            case 1:
                Collection collection3 = collection;
                if ((collection3 instanceof Collection) && collection3.isEmpty()) {
                    return true;
                }
                Iterator it2 = collection3.iterator();
                while (it2.hasNext()) {
                    if (!this.O.containsKey(it2.next())) {
                        return false;
                    }
                }
                return true;
            default:
                Collection collection4 = collection;
                if ((collection4 instanceof Collection) && collection4.isEmpty()) {
                    return true;
                }
                Iterator it3 = collection4.iterator();
                while (it3.hasNext()) {
                    if (!this.O.containsValue(it3.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.O.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.P) {
            case 0:
                C3166bh2 c3166bh2 = this.O;
                return new C3990em2(c3166bh2, ((InterfaceC1350Mz0) ((AbstractC4312g0) c3166bh2.a().c).entrySet()).iterator(), 0);
            case 1:
                C3166bh2 c3166bh3 = this.O;
                return new C3990em2(c3166bh3, ((InterfaceC1350Mz0) ((AbstractC4312g0) c3166bh3.a().c).entrySet()).iterator(), 1);
            default:
                C3166bh2 c3166bh4 = this.O;
                return new C3990em2(c3166bh4, ((InterfaceC1350Mz0) ((AbstractC4312g0) c3166bh4.a().c).entrySet()).iterator(), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    /* JADX WARN: Code duplicated, block: B:14:0x0039 A[ORIG_RETURN, RETURN] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v9 java.lang.Object, still in use, count: 2, list:
          (r2v9 java.lang.Object) from 0x002c: PHI (r2 I:??) = (r2v4 java.lang.Object), (r2v9 java.lang.Object) binds: [B:10:0x002b, B:36:0x002c] A[DONT_GENERATE, DONT_INLINE]
          (r2v9 java.lang.Object) from 0x001e: CHECK_CAST (java.util.Map$Entry) (r2v9 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // java.util.Set, java.util.Collection
    public final boolean remove(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = r4.P
            switch(r0) {
                case 0: goto L47;
                case 1: goto L3b;
                default: goto L5;
            }
        L5:
            bh2 r0 = r4.O
            Ig2 r1 = r0.P
            java.util.Iterator r1 = r1.iterator()
        Ld:
            r2 = r1
            em2 r2 = (defpackage.C3990em2) r2
            boolean r2 = r2.hasNext()
            if (r2 == 0) goto L2b
            r2 = r1
            em2 r2 = (defpackage.C3990em2) r2
            java.lang.Object r2 = r2.next()
            r3 = r2
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getValue()
            boolean r3 = defpackage.AbstractC2894ag3.b(r3, r5)
            if (r3 == 0) goto Ld
            goto L2c
        L2b:
            r2 = 0
        L2c:
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            if (r2 == 0) goto L39
            java.lang.Object r5 = r2.getKey()
            r0.remove(r5)
            r5 = 1
            goto L3a
        L39:
            r5 = 0
        L3a:
            return r5
        L3b:
            bh2 r0 = r4.O
            java.lang.Object r5 = r0.remove(r5)
            if (r5 == 0) goto L45
            r5 = 1
            goto L46
        L45:
            r5 = 0
        L46:
            return r5
        L47:
            boolean r0 = r5 instanceof java.util.Map.Entry
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L57
            boolean r0 = r5 instanceof defpackage.TE0
            if (r0 == 0) goto L55
            boolean r0 = r5 instanceof defpackage.WE0
            if (r0 == 0) goto L57
        L55:
            r0 = r2
            goto L58
        L57:
            r0 = r1
        L58:
            if (r0 != 0) goto L5b
            goto L6a
        L5b:
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r5 = r5.getKey()
            bh2 r0 = r4.O
            java.lang.Object r5 = r0.remove(r5)
            if (r5 == 0) goto L6a
            r1 = r2
        L6a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0861Ig2.remove(java.lang.Object):boolean");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        LB1 lb1;
        int i;
        boolean z;
        AbstractC0133Bg2 abstractC0133Bg2K;
        switch (this.P) {
            case 0:
                Iterator it = collection.iterator();
                while (true) {
                    boolean z2 = false;
                    while (it.hasNext()) {
                        if (this.O.remove(((Map.Entry) it.next()).getKey()) != null || z2) {
                            z2 = true;
                        }
                    }
                    return z2;
                }
            case 1:
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z3 = false;
                    while (it2.hasNext()) {
                        if (this.O.remove(it2.next()) != null || z3) {
                            z3 = true;
                        }
                    }
                    return z3;
                }
            default:
                Set setT0 = AbstractC6552oM.t0(collection);
                C3166bh2 c3166bh2 = this.O;
                boolean z4 = false;
                do {
                    synchronized (L63.a) {
                        C2898ah2 c2898ah2 = (C2898ah2) AbstractC0757Hg2.i(c3166bh2.O);
                        lb1 = c2898ah2.c;
                        i = c2898ah2.d;
                    }
                    KB1 kb1G = lb1.g();
                    Iterator it3 = c3166bh2.P.iterator();
                    while (true) {
                        z = true;
                        if (!((C3990em2) it3).hasNext()) {
                            LB1 lb1Build = kb1G.build();
                            if (!AbstractC2894ag3.b(lb1Build, lb1)) {
                                C2898ah2 c2898ah3 = c3166bh2.O;
                                synchronized (AbstractC0757Hg2.b) {
                                    abstractC0133Bg2K = AbstractC0757Hg2.k();
                                    C2898ah2 c2898ah4 = (C2898ah2) AbstractC0757Hg2.w(c2898ah3, c3166bh2, abstractC0133Bg2K);
                                    synchronized (L63.a) {
                                        int i2 = c2898ah4.d;
                                        if (i2 == i) {
                                            c2898ah4.c = lb1Build;
                                            c2898ah4.d = i2 + 1;
                                        } else {
                                            z = false;
                                        }
                                        break;
                                    }
                                }
                                AbstractC0757Hg2.n(abstractC0133Bg2K, c3166bh2);
                            }
                            return z4;
                        }
                        Map.Entry entry = (Map.Entry) ((C3990em2) it3).next();
                        if (setT0.contains(entry.getValue())) {
                            kb1G.remove(entry.getKey());
                            z4 = true;
                        }
                    }
                } while (!z);
                return z4;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        LB1 lb1;
        int i;
        boolean z;
        AbstractC0133Bg2 abstractC0133Bg2K;
        switch (this.P) {
            case 0:
                return d(collection);
            case 1:
                return e(collection);
            default:
                Set setT0 = AbstractC6552oM.t0(collection);
                C3166bh2 c3166bh2 = this.O;
                boolean z2 = false;
                do {
                    synchronized (L63.a) {
                        C2898ah2 c2898ah2 = (C2898ah2) AbstractC0757Hg2.i(c3166bh2.O);
                        lb1 = c2898ah2.c;
                        i = c2898ah2.d;
                    }
                    KB1 kb1G = lb1.g();
                    Iterator it = c3166bh2.P.iterator();
                    while (true) {
                        z = true;
                        if (!((C3990em2) it).hasNext()) {
                            LB1 lb1Build = kb1G.build();
                            if (!AbstractC2894ag3.b(lb1Build, lb1)) {
                                C2898ah2 c2898ah3 = c3166bh2.O;
                                synchronized (AbstractC0757Hg2.b) {
                                    abstractC0133Bg2K = AbstractC0757Hg2.k();
                                    C2898ah2 c2898ah4 = (C2898ah2) AbstractC0757Hg2.w(c2898ah3, c3166bh2, abstractC0133Bg2K);
                                    synchronized (L63.a) {
                                        int i2 = c2898ah4.d;
                                        if (i2 == i) {
                                            c2898ah4.c = lb1Build;
                                            c2898ah4.d = i2 + 1;
                                        } else {
                                            z = false;
                                        }
                                        break;
                                    }
                                }
                                AbstractC0757Hg2.n(abstractC0133Bg2K, c3166bh2);
                            }
                            return z2;
                        }
                        Map.Entry entry = (Map.Entry) ((C3990em2) it).next();
                        if (!setT0.contains(entry.getValue())) {
                            kb1G.remove(entry.getKey());
                            z2 = true;
                        }
                    }
                } while (!z);
                return z2;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.O.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return UN1.e(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return UN1.f(this, objArr);
    }
}
