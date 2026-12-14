package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: bh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3166bh2 implements InterfaceC4258fm2, Map, XE0 {
    public C2898ah2 O;
    public final C0861Ig2 P;
    public final C0861Ig2 Q;
    public final C0861Ig2 R;

    public C3166bh2() {
        BB1 bb1 = BB1.Q;
        C2898ah2 c2898ah2 = new C2898ah2(bb1);
        if (AbstractC0757Hg2.a.i() != null) {
            C2898ah2 c2898ah3 = new C2898ah2(bb1);
            c2898ah3.a = 1;
            c2898ah2.b = c2898ah3;
        }
        this.O = c2898ah2;
        this.P = new C0861Ig2(this, 0);
        this.Q = new C0861Ig2(this, 1);
        this.R = new C0861Ig2(this, 2);
    }

    public final C2898ah2 a() {
        return (C2898ah2) AbstractC0757Hg2.t(this.O, this);
    }

    @Override // java.util.Map
    public final void clear() {
        AbstractC0133Bg2 abstractC0133Bg2K;
        C2898ah2 c2898ah2 = (C2898ah2) AbstractC0757Hg2.i(this.O);
        BB1 bb1 = BB1.Q;
        if (bb1 != c2898ah2.c) {
            C2898ah2 c2898ah3 = this.O;
            synchronized (AbstractC0757Hg2.b) {
                abstractC0133Bg2K = AbstractC0757Hg2.k();
                C2898ah2 c2898ah4 = (C2898ah2) AbstractC0757Hg2.w(c2898ah3, this, abstractC0133Bg2K);
                synchronized (L63.a) {
                    c2898ah4.c = bb1;
                    c2898ah4.d++;
                }
            }
            AbstractC0757Hg2.n(abstractC0133Bg2K, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return a().c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return a().c.containsValue(obj);
    }

    @Override // defpackage.InterfaceC4258fm2
    public final AbstractC5061im2 d() {
        return this.O;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.P;
    }

    @Override // defpackage.InterfaceC4258fm2
    public final void f(AbstractC5061im2 abstractC5061im2) {
        this.O = (C2898ah2) abstractC5061im2;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return a().c.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((AbstractC4312g0) a().c).isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.Q;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        LB1 lb1;
        int i;
        Object objPut;
        AbstractC0133Bg2 abstractC0133Bg2K;
        boolean z;
        do {
            Object obj3 = L63.a;
            synchronized (obj3) {
                C2898ah2 c2898ah2 = (C2898ah2) AbstractC0757Hg2.i(this.O);
                lb1 = c2898ah2.c;
                i = c2898ah2.d;
            }
            DB1 db1 = (DB1) lb1.g();
            objPut = db1.put(obj, obj2);
            LB1 lb1Build = db1.build();
            if (AbstractC2894ag3.b(lb1Build, lb1)) {
                break;
            }
            C2898ah2 c2898ah3 = this.O;
            synchronized (AbstractC0757Hg2.b) {
                abstractC0133Bg2K = AbstractC0757Hg2.k();
                C2898ah2 c2898ah4 = (C2898ah2) AbstractC0757Hg2.w(c2898ah3, this, abstractC0133Bg2K);
                synchronized (obj3) {
                    int i2 = c2898ah4.d;
                    if (i2 == i) {
                        c2898ah4.c = lb1Build;
                        c2898ah4.d = i2 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC0757Hg2.n(abstractC0133Bg2K, this);
        } while (!z);
        return objPut;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x004a */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void putAll(java.util.Map r8) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = defpackage.L63.a
            monitor-enter(r0)
            ah2 r1 = r7.O     // Catch: java.lang.Throwable -> L51
            im2 r1 = defpackage.AbstractC0757Hg2.i(r1)     // Catch: java.lang.Throwable -> L51
            ah2 r1 = (defpackage.C2898ah2) r1     // Catch: java.lang.Throwable -> L51
            LB1 r2 = r1.c     // Catch: java.lang.Throwable -> L51
            int r1 = r1.d     // Catch: java.lang.Throwable -> L51
            monitor-exit(r0)
            KB1 r3 = r2.g()
            DB1 r3 = (defpackage.DB1) r3
            r3.putAll(r8)
            LB1 r3 = r3.build()
            boolean r2 = defpackage.AbstractC2894ag3.b(r3, r2)
            if (r2 != 0) goto L50
            ah2 r2 = r7.O
            java.lang.Object r4 = defpackage.AbstractC0757Hg2.b
            monitor-enter(r4)
            Bg2 r5 = defpackage.AbstractC0757Hg2.k()     // Catch: java.lang.Throwable -> L4a
            im2 r2 = defpackage.AbstractC0757Hg2.w(r2, r7, r5)     // Catch: java.lang.Throwable -> L4a
            ah2 r2 = (defpackage.C2898ah2) r2     // Catch: java.lang.Throwable -> L4a
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L4a
            int r6 = r2.d     // Catch: java.lang.Throwable -> L3f
            if (r6 != r1) goto L41
            r2.c = r3     // Catch: java.lang.Throwable -> L3f
            int r6 = r6 + 1
            r2.d = r6     // Catch: java.lang.Throwable -> L3f
            r1 = 1
            goto L42
        L3f:
            r8 = move-exception
            goto L4c
        L41:
            r1 = 0
        L42:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r4)
            defpackage.AbstractC0757Hg2.n(r5, r7)
            if (r1 == 0) goto L0
            goto L50
        L4a:
            r8 = move-exception
            goto L4e
        L4c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            throw r8     // Catch: java.lang.Throwable -> L4a
        L4e:
            monitor-exit(r4)
            throw r8
        L50:
            return
        L51:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3166bh2.putAll(java.util.Map):void");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        LB1 lb1;
        int i;
        Object objRemove;
        AbstractC0133Bg2 abstractC0133Bg2K;
        boolean z;
        do {
            Object obj2 = L63.a;
            synchronized (obj2) {
                C2898ah2 c2898ah2 = (C2898ah2) AbstractC0757Hg2.i(this.O);
                lb1 = c2898ah2.c;
                i = c2898ah2.d;
            }
            KB1 kb1G = lb1.g();
            objRemove = kb1G.remove(obj);
            LB1 lb1Build = kb1G.build();
            if (AbstractC2894ag3.b(lb1Build, lb1)) {
                break;
            }
            C2898ah2 c2898ah3 = this.O;
            synchronized (AbstractC0757Hg2.b) {
                abstractC0133Bg2K = AbstractC0757Hg2.k();
                C2898ah2 c2898ah4 = (C2898ah2) AbstractC0757Hg2.w(c2898ah3, this, abstractC0133Bg2K);
                synchronized (obj2) {
                    int i2 = c2898ah4.d;
                    if (i2 == i) {
                        c2898ah4.c = lb1Build;
                        c2898ah4.d = i2 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC0757Hg2.n(abstractC0133Bg2K, this);
        } while (!z);
        return objRemove;
    }

    @Override // java.util.Map
    public final int size() {
        AbstractC4312g0 abstractC4312g0 = (AbstractC4312g0) a().c;
        abstractC4312g0.getClass();
        return ((BB1) abstractC4312g0).P;
    }

    public final String toString() {
        return "SnapshotStateMap(value=" + ((C2898ah2) AbstractC0757Hg2.i(this.O)).c + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.R;
    }
}
