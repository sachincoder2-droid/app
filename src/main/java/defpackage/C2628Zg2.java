package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: Zg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2628Zg2 implements InterfaceC4258fm2, List, RandomAccess, VE0 {
    public C2524Yg2 O;

    public C2628Zg2() {
        C3413cd2 c3413cd2 = C3413cd2.P;
        C2524Yg2 c2524Yg2 = new C2524Yg2(c3413cd2);
        if (AbstractC0757Hg2.a.i() != null) {
            C2524Yg2 c2524Yg3 = new C2524Yg2(c3413cd2);
            c2524Yg3.a = 1;
            c2524Yg2.b = c2524Yg3;
        }
        this.O = c2524Yg2;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0049 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean add(java.lang.Object r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = defpackage.I63.a
            monitor-enter(r0)
            Yg2 r1 = r9.O     // Catch: java.lang.Throwable -> L4f
            im2 r1 = defpackage.AbstractC0757Hg2.i(r1)     // Catch: java.lang.Throwable -> L4f
            Yg2 r1 = (defpackage.C2524Yg2) r1     // Catch: java.lang.Throwable -> L4f
            int r2 = r1.d     // Catch: java.lang.Throwable -> L4f
            l0 r1 = r1.c     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r0)
            l0 r3 = r1.f(r10)
            boolean r1 = r3.equals(r1)
            r4 = 0
            if (r1 == 0) goto L1c
            goto L48
        L1c:
            Yg2 r1 = r9.O
            java.lang.Object r5 = defpackage.AbstractC0757Hg2.b
            monitor-enter(r5)
            Bg2 r6 = defpackage.AbstractC0757Hg2.k()     // Catch: java.lang.Throwable -> L49
            im2 r1 = defpackage.AbstractC0757Hg2.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L49
            Yg2 r1 = (defpackage.C2524Yg2) r1     // Catch: java.lang.Throwable -> L49
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L49
            int r7 = r1.d     // Catch: java.lang.Throwable -> L3e
            r8 = 1
            if (r7 != r2) goto L40
            r1.c = r3     // Catch: java.lang.Throwable -> L3e
            int r2 = r1.e     // Catch: java.lang.Throwable -> L3e
            int r2 = r2 + r8
            r1.e = r2     // Catch: java.lang.Throwable -> L3e
            int r7 = r7 + 1
            r1.d = r7     // Catch: java.lang.Throwable -> L3e
            r4 = r8
            goto L40
        L3e:
            r10 = move-exception
            goto L4b
        L40:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L49
            monitor-exit(r5)
            defpackage.AbstractC0757Hg2.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L48:
            return r4
        L49:
            r10 = move-exception
            goto L4d
        L4b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L49
            throw r10     // Catch: java.lang.Throwable -> L49
        L4d:
            monitor-exit(r5)
            throw r10
        L4f:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2628Zg2.add(java.lang.Object):boolean");
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return j(new C3811e7(i, collection));
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        AbstractC0133Bg2 abstractC0133Bg2K;
        C2524Yg2 c2524Yg2 = this.O;
        synchronized (AbstractC0757Hg2.b) {
            abstractC0133Bg2K = AbstractC0757Hg2.k();
            C2524Yg2 c2524Yg3 = (C2524Yg2) AbstractC0757Hg2.w(c2524Yg2, this, abstractC0133Bg2K);
            synchronized (I63.a) {
                c2524Yg3.c = C3413cd2.P;
                c2524Yg3.d++;
                c2524Yg3.e++;
            }
        }
        AbstractC0757Hg2.n(abstractC0133Bg2K, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return h().c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return h().c.containsAll(collection);
    }

    @Override // defpackage.InterfaceC4258fm2
    public final AbstractC5061im2 d() {
        return this.O;
    }

    @Override // defpackage.InterfaceC4258fm2
    public final void f(AbstractC5061im2 abstractC5061im2) {
        abstractC5061im2.b = this.O;
        this.O = (C2524Yg2) abstractC5061im2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return h().c.get(i);
    }

    public final C2524Yg2 h() {
        return (C2524Yg2) AbstractC0757Hg2.t(this.O, this);
    }

    public final int i() {
        return ((C2524Yg2) AbstractC0757Hg2.i(this.O)).e;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return h().c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return h().c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    public final boolean j(InterfaceC0139Bi0 interfaceC0139Bi0) {
        int i;
        AbstractC5650l0 abstractC5650l0;
        Object objK;
        AbstractC0133Bg2 abstractC0133Bg2K;
        boolean z;
        do {
            Object obj = I63.a;
            synchronized (obj) {
                C2524Yg2 c2524Yg2 = (C2524Yg2) AbstractC0757Hg2.i(this.O);
                i = c2524Yg2.d;
                abstractC5650l0 = c2524Yg2.c;
            }
            PB1 pb1I = abstractC5650l0.i();
            objK = interfaceC0139Bi0.k(pb1I);
            AbstractC5650l0 abstractC5650l0F = pb1I.f();
            if (AbstractC2894ag3.b(abstractC5650l0F, abstractC5650l0)) {
                break;
            }
            C2524Yg2 c2524Yg3 = this.O;
            synchronized (AbstractC0757Hg2.b) {
                abstractC0133Bg2K = AbstractC0757Hg2.k();
                C2524Yg2 c2524Yg4 = (C2524Yg2) AbstractC0757Hg2.w(c2524Yg3, this, abstractC0133Bg2K);
                synchronized (obj) {
                    int i2 = c2524Yg4.d;
                    if (i2 == i) {
                        c2524Yg4.c = abstractC5650l0F;
                        c2524Yg4.d = i2 + 1;
                        z = true;
                        c2524Yg4.e++;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC0757Hg2.n(abstractC0133Bg2K, this);
        } while (!z);
        return ((Boolean) objK).booleanValue();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return h().c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C2042Tq0(this, 0);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        AbstractC5650l0 abstractC5650l0;
        AbstractC0133Bg2 abstractC0133Bg2K;
        boolean z;
        Object obj = get(i);
        do {
            Object obj2 = I63.a;
            synchronized (obj2) {
                C2524Yg2 c2524Yg2 = (C2524Yg2) AbstractC0757Hg2.i(this.O);
                i2 = c2524Yg2.d;
                abstractC5650l0 = c2524Yg2.c;
            }
            AbstractC5650l0 abstractC5650l0K = abstractC5650l0.k(i);
            if (AbstractC2894ag3.b(abstractC5650l0K, abstractC5650l0)) {
                break;
            }
            C2524Yg2 c2524Yg3 = this.O;
            synchronized (AbstractC0757Hg2.b) {
                abstractC0133Bg2K = AbstractC0757Hg2.k();
                C2524Yg2 c2524Yg4 = (C2524Yg2) AbstractC0757Hg2.w(c2524Yg3, this, abstractC0133Bg2K);
                synchronized (obj2) {
                    int i3 = c2524Yg4.d;
                    if (i3 == i2) {
                        c2524Yg4.c = abstractC5650l0K;
                        z = true;
                        c2524Yg4.e++;
                        c2524Yg4.d = i3 + 1;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC0757Hg2.n(abstractC0133Bg2K, this);
        } while (!z);
        return obj;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x004f */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean removeAll(java.util.Collection r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = defpackage.I63.a
            monitor-enter(r0)
            Yg2 r1 = r9.O     // Catch: java.lang.Throwable -> L55
            im2 r1 = defpackage.AbstractC0757Hg2.i(r1)     // Catch: java.lang.Throwable -> L55
            Yg2 r1 = (defpackage.C2524Yg2) r1     // Catch: java.lang.Throwable -> L55
            int r2 = r1.d     // Catch: java.lang.Throwable -> L55
            l0 r1 = r1.c     // Catch: java.lang.Throwable -> L55
            monitor-exit(r0)
            k0 r3 = new k0
            r4 = 0
            r3.<init>(r4, r10)
            l0 r3 = r1.j(r3)
            boolean r1 = defpackage.AbstractC2894ag3.b(r3, r1)
            r4 = 0
            if (r1 == 0) goto L22
            goto L4e
        L22:
            Yg2 r1 = r9.O
            java.lang.Object r5 = defpackage.AbstractC0757Hg2.b
            monitor-enter(r5)
            Bg2 r6 = defpackage.AbstractC0757Hg2.k()     // Catch: java.lang.Throwable -> L4f
            im2 r1 = defpackage.AbstractC0757Hg2.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L4f
            Yg2 r1 = (defpackage.C2524Yg2) r1     // Catch: java.lang.Throwable -> L4f
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L4f
            int r7 = r1.d     // Catch: java.lang.Throwable -> L44
            r8 = 1
            if (r7 != r2) goto L46
            r1.c = r3     // Catch: java.lang.Throwable -> L44
            int r2 = r1.e     // Catch: java.lang.Throwable -> L44
            int r2 = r2 + r8
            r1.e = r2     // Catch: java.lang.Throwable -> L44
            int r7 = r7 + 1
            r1.d = r7     // Catch: java.lang.Throwable -> L44
            r4 = r8
            goto L46
        L44:
            r10 = move-exception
            goto L51
        L46:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r5)
            defpackage.AbstractC0757Hg2.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L4e:
            return r4
        L4f:
            r10 = move-exception
            goto L53
        L51:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4f
            throw r10     // Catch: java.lang.Throwable -> L4f
        L53:
            monitor-exit(r5)
            throw r10
        L55:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2628Zg2.removeAll(java.util.Collection):boolean");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return j(new C5382k0(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        AbstractC5650l0 abstractC5650l0;
        AbstractC0133Bg2 abstractC0133Bg2K;
        boolean z;
        Object obj2 = get(i);
        do {
            Object obj3 = I63.a;
            synchronized (obj3) {
                C2524Yg2 c2524Yg2 = (C2524Yg2) AbstractC0757Hg2.i(this.O);
                i2 = c2524Yg2.d;
                abstractC5650l0 = c2524Yg2.c;
            }
            AbstractC5650l0 abstractC5650l0L = abstractC5650l0.l(i, obj);
            if (abstractC5650l0L.equals(abstractC5650l0)) {
                break;
            }
            C2524Yg2 c2524Yg3 = this.O;
            synchronized (AbstractC0757Hg2.b) {
                abstractC0133Bg2K = AbstractC0757Hg2.k();
                C2524Yg2 c2524Yg4 = (C2524Yg2) AbstractC0757Hg2.w(c2524Yg3, this, abstractC0133Bg2K);
                synchronized (obj3) {
                    int i3 = c2524Yg4.d;
                    if (i3 == i2) {
                        c2524Yg4.c = abstractC5650l0L;
                        c2524Yg4.d = i3 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC0757Hg2.n(abstractC0133Bg2K, this);
        } while (!z);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return h().c.d();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (i >= 0 && i <= i2 && i2 <= size()) {
            return new C3196bo2(this, i, i2);
        }
        Se3.d("fromIndex or toIndex are out of bounds");
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return UN1.e(this);
    }

    public final String toString() {
        return "SnapshotStateList(value=" + ((C2524Yg2) AbstractC0757Hg2.i(this.O)).c + ")@" + hashCode();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0049 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean addAll(java.util.Collection r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = defpackage.I63.a
            monitor-enter(r0)
            Yg2 r1 = r9.O     // Catch: java.lang.Throwable -> L4f
            im2 r1 = defpackage.AbstractC0757Hg2.i(r1)     // Catch: java.lang.Throwable -> L4f
            Yg2 r1 = (defpackage.C2524Yg2) r1     // Catch: java.lang.Throwable -> L4f
            int r2 = r1.d     // Catch: java.lang.Throwable -> L4f
            l0 r1 = r1.c     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r0)
            l0 r3 = r1.h(r10)
            boolean r1 = defpackage.AbstractC2894ag3.b(r3, r1)
            r4 = 0
            if (r1 == 0) goto L1c
            goto L48
        L1c:
            Yg2 r1 = r9.O
            java.lang.Object r5 = defpackage.AbstractC0757Hg2.b
            monitor-enter(r5)
            Bg2 r6 = defpackage.AbstractC0757Hg2.k()     // Catch: java.lang.Throwable -> L49
            im2 r1 = defpackage.AbstractC0757Hg2.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L49
            Yg2 r1 = (defpackage.C2524Yg2) r1     // Catch: java.lang.Throwable -> L49
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L49
            int r7 = r1.d     // Catch: java.lang.Throwable -> L3e
            r8 = 1
            if (r7 != r2) goto L40
            r1.c = r3     // Catch: java.lang.Throwable -> L3e
            int r2 = r1.e     // Catch: java.lang.Throwable -> L3e
            int r2 = r2 + r8
            r1.e = r2     // Catch: java.lang.Throwable -> L3e
            int r7 = r7 + 1
            r1.d = r7     // Catch: java.lang.Throwable -> L3e
            r4 = r8
            goto L40
        L3e:
            r10 = move-exception
            goto L4b
        L40:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L49
            monitor-exit(r5)
            defpackage.AbstractC0757Hg2.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L48:
            return r4
        L49:
            r10 = move-exception
            goto L4d
        L4b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L49
            throw r10     // Catch: java.lang.Throwable -> L49
        L4d:
            monitor-exit(r5)
            throw r10
        L4f:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2628Zg2.addAll(java.util.Collection):boolean");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new C2042Tq0(this, i);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return UN1.f(this, objArr);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0047 */
    @Override // java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void add(int r8, java.lang.Object r9) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = defpackage.I63.a
            monitor-enter(r0)
            Yg2 r1 = r7.O     // Catch: java.lang.Throwable -> L4d
            im2 r1 = defpackage.AbstractC0757Hg2.i(r1)     // Catch: java.lang.Throwable -> L4d
            Yg2 r1 = (defpackage.C2524Yg2) r1     // Catch: java.lang.Throwable -> L4d
            int r2 = r1.d     // Catch: java.lang.Throwable -> L4d
            l0 r1 = r1.c     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r0)
            l0 r3 = r1.e(r8, r9)
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L1b
            goto L46
        L1b:
            Yg2 r1 = r7.O
            java.lang.Object r4 = defpackage.AbstractC0757Hg2.b
            monitor-enter(r4)
            Bg2 r5 = defpackage.AbstractC0757Hg2.k()     // Catch: java.lang.Throwable -> L47
            im2 r1 = defpackage.AbstractC0757Hg2.w(r1, r7, r5)     // Catch: java.lang.Throwable -> L47
            Yg2 r1 = (defpackage.C2524Yg2) r1     // Catch: java.lang.Throwable -> L47
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L47
            int r6 = r1.d     // Catch: java.lang.Throwable -> L3c
            if (r6 != r2) goto L3e
            r1.c = r3     // Catch: java.lang.Throwable -> L3c
            int r2 = r1.e     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            int r2 = r2 + r3
            r1.e = r2     // Catch: java.lang.Throwable -> L3c
            int r6 = r6 + 1
            r1.d = r6     // Catch: java.lang.Throwable -> L3c
            goto L3f
        L3c:
            r8 = move-exception
            goto L49
        L3e:
            r3 = 0
        L3f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            monitor-exit(r4)
            defpackage.AbstractC0757Hg2.n(r5, r7)
            if (r3 == 0) goto L0
        L46:
            return
        L47:
            r8 = move-exception
            goto L4b
        L49:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            throw r8     // Catch: java.lang.Throwable -> L47
        L4b:
            monitor-exit(r4)
            throw r8
        L4d:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2628Zg2.add(int, java.lang.Object):void");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        AbstractC5650l0 abstractC5650l0;
        boolean z;
        AbstractC0133Bg2 abstractC0133Bg2K;
        do {
            Object obj2 = I63.a;
            synchronized (obj2) {
                C2524Yg2 c2524Yg2 = (C2524Yg2) AbstractC0757Hg2.i(this.O);
                i = c2524Yg2.d;
                abstractC5650l0 = c2524Yg2.c;
            }
            int iIndexOf = abstractC5650l0.indexOf(obj);
            AbstractC5650l0 abstractC5650l0K = iIndexOf != -1 ? abstractC5650l0.k(iIndexOf) : abstractC5650l0;
            z = false;
            if (AbstractC2894ag3.b(abstractC5650l0K, abstractC5650l0)) {
                return false;
            }
            C2524Yg2 c2524Yg3 = this.O;
            synchronized (AbstractC0757Hg2.b) {
                try {
                    abstractC0133Bg2K = AbstractC0757Hg2.k();
                    C2524Yg2 c2524Yg4 = (C2524Yg2) AbstractC0757Hg2.w(c2524Yg3, this, abstractC0133Bg2K);
                    synchronized (obj2) {
                        try {
                            int i2 = c2524Yg4.d;
                            if (i2 == i) {
                                c2524Yg4.c = abstractC5650l0K;
                                c2524Yg4.e++;
                                c2524Yg4.d = i2 + 1;
                                z = true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            AbstractC0757Hg2.n(abstractC0133Bg2K, this);
        } while (!z);
        return true;
    }
}
