package defpackage;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: bo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3196bo2 implements List, VE0 {
    public final C2628Zg2 O;
    public final int P;
    public int Q;
    public int R;

    public C3196bo2(C2628Zg2 c2628Zg2, int i, int i2) {
        this.O = c2628Zg2;
        this.P = i;
        this.Q = c2628Zg2.i();
        this.R = i2 - i;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        d();
        int i = this.P + this.R;
        C2628Zg2 c2628Zg2 = this.O;
        c2628Zg2.add(i, obj);
        this.R++;
        this.Q = c2628Zg2.i();
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.R, collection);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0063 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void clear() {
        /*
            r11 = this;
            int r0 = r11.R
            if (r0 <= 0) goto L77
            r11.d()
            Zg2 r0 = r11.O
            int r1 = r11.P
            int r2 = r11.R
            int r2 = r2 + r1
            r0.getClass()
        L11:
            java.lang.Object r3 = defpackage.I63.a
            monitor-enter(r3)
            Yg2 r4 = r0.O     // Catch: java.lang.Throwable -> L74
            im2 r4 = defpackage.AbstractC0757Hg2.i(r4)     // Catch: java.lang.Throwable -> L74
            Yg2 r4 = (defpackage.C2524Yg2) r4     // Catch: java.lang.Throwable -> L74
            int r5 = r4.d     // Catch: java.lang.Throwable -> L74
            l0 r4 = r4.c     // Catch: java.lang.Throwable -> L74
            monitor-exit(r3)
            PB1 r6 = r4.i()
            java.util.List r7 = r6.subList(r1, r2)
            r7.clear()
            l0 r6 = r6.f()
            boolean r4 = defpackage.AbstractC2894ag3.b(r6, r4)
            r7 = 0
            if (r4 != 0) goto L69
            Yg2 r4 = r0.O
            java.lang.Object r8 = defpackage.AbstractC0757Hg2.b
            monitor-enter(r8)
            Bg2 r9 = defpackage.AbstractC0757Hg2.k()     // Catch: java.lang.Throwable -> L63
            im2 r4 = defpackage.AbstractC0757Hg2.w(r4, r0, r9)     // Catch: java.lang.Throwable -> L63
            Yg2 r4 = (defpackage.C2524Yg2) r4     // Catch: java.lang.Throwable -> L63
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L63
            int r10 = r4.d     // Catch: java.lang.Throwable -> L58
            if (r10 != r5) goto L5a
            r4.c = r6     // Catch: java.lang.Throwable -> L58
            int r10 = r10 + 1
            r4.d = r10     // Catch: java.lang.Throwable -> L58
            int r5 = r4.e     // Catch: java.lang.Throwable -> L58
            r6 = 1
            int r5 = r5 + r6
            r4.e = r5     // Catch: java.lang.Throwable -> L58
            goto L5b
        L58:
            r0 = move-exception
            goto L65
        L5a:
            r6 = r7
        L5b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L63
            monitor-exit(r8)
            defpackage.AbstractC0757Hg2.n(r9, r0)
            if (r6 == 0) goto L11
            goto L69
        L63:
            r0 = move-exception
            goto L67
        L65:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L63
            throw r0     // Catch: java.lang.Throwable -> L63
        L67:
            monitor-exit(r8)
            throw r0
        L69:
            r11.R = r7
            Zg2 r0 = r11.O
            int r0 = r0.i()
            r11.Q = r0
            goto L77
        L74:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3196bo2.clear():void");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void d() {
        if (this.O.i() != this.Q) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        d();
        I63.b(i, this.R);
        return this.O.get(this.P + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        d();
        int i = this.R;
        int i2 = this.P;
        Iterator it = AbstractC9316yf3.o(i2, i + i2).iterator();
        while (it.hasNext()) {
            int iA = ((TB0) it).a();
            if (AbstractC2894ag3.b(obj, this.O.get(iA))) {
                return iA - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.R == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        d();
        int i = this.R;
        int i2 = this.P;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (AbstractC2894ag3.b(obj, this.O.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0061 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean retainAll(java.util.Collection r14) {
        /*
            r13 = this;
            r13.d()
            Zg2 r0 = r13.O
            int r1 = r13.P
            int r2 = r13.R
            int r2 = r2 + r1
            int r3 = r0.size()
        Le:
            java.lang.Object r4 = defpackage.I63.a
            monitor-enter(r4)
            Yg2 r5 = r0.O     // Catch: java.lang.Throwable -> L80
            im2 r5 = defpackage.AbstractC0757Hg2.i(r5)     // Catch: java.lang.Throwable -> L80
            Yg2 r5 = (defpackage.C2524Yg2) r5     // Catch: java.lang.Throwable -> L80
            int r6 = r5.d     // Catch: java.lang.Throwable -> L80
            l0 r5 = r5.c     // Catch: java.lang.Throwable -> L80
            monitor-exit(r4)
            PB1 r7 = r5.i()
            java.util.List r8 = r7.subList(r1, r2)
            r8.retainAll(r14)
            l0 r7 = r7.f()
            boolean r5 = defpackage.AbstractC2894ag3.b(r7, r5)
            r8 = 1
            r9 = 0
            if (r5 != 0) goto L67
            Yg2 r5 = r0.O
            java.lang.Object r10 = defpackage.AbstractC0757Hg2.b
            monitor-enter(r10)
            Bg2 r11 = defpackage.AbstractC0757Hg2.k()     // Catch: java.lang.Throwable -> L61
            im2 r5 = defpackage.AbstractC0757Hg2.w(r5, r0, r11)     // Catch: java.lang.Throwable -> L61
            Yg2 r5 = (defpackage.C2524Yg2) r5     // Catch: java.lang.Throwable -> L61
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L61
            int r12 = r5.d     // Catch: java.lang.Throwable -> L56
            if (r12 != r6) goto L58
            r5.c = r7     // Catch: java.lang.Throwable -> L56
            int r12 = r12 + 1
            r5.d = r12     // Catch: java.lang.Throwable -> L56
            int r6 = r5.e     // Catch: java.lang.Throwable -> L56
            int r6 = r6 + r8
            r5.e = r6     // Catch: java.lang.Throwable -> L56
            r5 = r8
            goto L59
        L56:
            r14 = move-exception
            goto L63
        L58:
            r5 = r9
        L59:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L61
            monitor-exit(r10)
            defpackage.AbstractC0757Hg2.n(r11, r0)
            if (r5 == 0) goto Le
            goto L67
        L61:
            r14 = move-exception
            goto L65
        L63:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L61
            throw r14     // Catch: java.lang.Throwable -> L61
        L65:
            monitor-exit(r10)
            throw r14
        L67:
            int r14 = r0.size()
            int r3 = r3 - r14
            if (r3 <= 0) goto L7b
            Zg2 r14 = r13.O
            int r14 = r14.i()
            r13.Q = r14
            int r14 = r13.R
            int r14 = r14 - r3
            r13.R = r14
        L7b:
            if (r3 <= 0) goto L7e
            goto L7f
        L7e:
            r8 = r9
        L7f:
            return r8
        L80:
            r14 = move-exception
            monitor-exit(r4)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3196bo2.retainAll(java.util.Collection):boolean");
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        I63.b(i, this.R);
        d();
        int i2 = i + this.P;
        C2628Zg2 c2628Zg2 = this.O;
        Object obj2 = c2628Zg2.set(i2, obj);
        this.Q = c2628Zg2.i();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.R;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= this.R)) {
            Se3.d("fromIndex or toIndex are out of bounds");
            throw null;
        }
        d();
        int i3 = this.P;
        return new C3196bo2(this.O, i + i3, i2 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return UN1.e(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        d();
        C5230jQ1 c5230jQ1 = new C5230jQ1();
        c5230jQ1.O = i - 1;
        return new XU1(c5230jQ1, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return UN1.f(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        d();
        int i2 = i + this.P;
        C2628Zg2 c2628Zg2 = this.O;
        boolean zAddAll = c2628Zg2.addAll(i2, collection);
        if (zAddAll) {
            this.R = collection.size() + this.R;
            this.Q = c2628Zg2.i();
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object remove(int i) {
        d();
        int i2 = this.P + i;
        C2628Zg2 c2628Zg2 = this.O;
        Object objRemove = c2628Zg2.remove(i2);
        this.R--;
        this.Q = c2628Zg2.i();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        d();
        int i2 = this.P + i;
        C2628Zg2 c2628Zg2 = this.O;
        c2628Zg2.add(i2, obj);
        this.R++;
        this.Q = c2628Zg2.i();
    }
}
