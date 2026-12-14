package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: qQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7104qQ extends AbstractC8175uQ {
    public final int a;
    public final boolean b;
    public final boolean c;
    public HashSet d;
    public final LinkedHashSet e = new LinkedHashSet();
    public final C9126xy1 f = T03.h(C9457zB1.R, C0675Gm0.b0);
    public final /* synthetic */ C7639sQ g;

    public C7104qQ(C7639sQ c7639sQ, int i, boolean z, boolean z2, C5597kn c5597kn) {
        this.g = c7639sQ;
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // defpackage.AbstractC8175uQ
    public final void a(C8979xQ c8979xQ, JN jn) {
        this.g.b.a(c8979xQ, jn);
    }

    @Override // defpackage.AbstractC8175uQ
    public final void b() {
        this.g.z--;
    }

    @Override // defpackage.AbstractC8175uQ
    public final boolean c() {
        return this.g.b.c();
    }

    @Override // defpackage.AbstractC8175uQ
    public final boolean d() {
        return this.b;
    }

    @Override // defpackage.AbstractC8175uQ
    public final boolean e() {
        return this.c;
    }

    @Override // defpackage.AbstractC8175uQ
    public final AB1 f() {
        return (AB1) this.f.getValue();
    }

    @Override // defpackage.AbstractC8175uQ
    public final int g() {
        return this.a;
    }

    @Override // defpackage.AbstractC8175uQ
    public final PU h() {
        return this.g.b.h();
    }

    @Override // defpackage.AbstractC8175uQ
    public final void i(C8979xQ c8979xQ) {
        C7639sQ c7639sQ = this.g;
        c7639sQ.b.i(c7639sQ.g);
        c7639sQ.b.i(c8979xQ);
    }

    @Override // defpackage.AbstractC8175uQ
    public final AbstractC3175bj1 j(AbstractC3442cj1 abstractC3442cj1) {
        return this.g.b.j(abstractC3442cj1);
    }

    @Override // defpackage.AbstractC8175uQ
    public final void k(Set set) {
        HashSet hashSet = this.d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // defpackage.AbstractC8175uQ
    public final void l(C7639sQ c7639sQ) {
        this.e.add(c7639sQ);
    }

    @Override // defpackage.AbstractC8175uQ
    public final void m(C8979xQ c8979xQ) {
        this.g.b.m(c8979xQ);
    }

    @Override // defpackage.AbstractC8175uQ
    public final void n() {
        this.g.z++;
    }

    @Override // defpackage.AbstractC8175uQ
    public final void o(C7639sQ c7639sQ) {
        HashSet hashSet = this.d;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((Set) it.next()).remove(c7639sQ.c);
            }
        }
        ZF2.a(this.e).remove(c7639sQ);
    }

    @Override // defpackage.AbstractC8175uQ
    public final void p(C8979xQ c8979xQ) {
        this.g.b.p(c8979xQ);
    }

    public final void q() {
        LinkedHashSet<C7639sQ> linkedHashSet = this.e;
        if (!linkedHashSet.isEmpty()) {
            HashSet hashSet = this.d;
            if (hashSet != null) {
                for (C7639sQ c7639sQ : linkedHashSet) {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((Set) it.next()).remove(c7639sQ.c);
                    }
                }
            }
            linkedHashSet.clear();
        }
    }
}
