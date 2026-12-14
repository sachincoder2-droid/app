package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: wE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C8664wE0 extends BE0 implements Iterable {
    public final ArrayList O;

    public C8664wE0() {
        this.O = new ArrayList();
    }

    @Override // defpackage.BE0
    public final BE0 d() {
        ArrayList arrayList = this.O;
        if (arrayList.isEmpty()) {
            return new C8664wE0();
        }
        C8664wE0 c8664wE0 = new C8664wE0(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c8664wE0.m(((BE0) it.next()).d());
        }
        return c8664wE0;
    }

    @Override // defpackage.BE0
    public final boolean e() {
        ArrayList arrayList = this.O;
        if (arrayList.size() == 1) {
            return ((BE0) arrayList.get(0)).e();
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof C8664wE0) && ((C8664wE0) obj).O.equals(this.O));
    }

    @Override // defpackage.BE0
    public final double f() {
        ArrayList arrayList = this.O;
        if (arrayList.size() == 1) {
            return ((BE0) arrayList.get(0)).f();
        }
        throw new IllegalStateException();
    }

    public final int hashCode() {
        return this.O.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.O.iterator();
    }

    @Override // defpackage.BE0
    public final long j() {
        ArrayList arrayList = this.O;
        if (arrayList.size() == 1) {
            return ((BE0) arrayList.get(0)).j();
        }
        throw new IllegalStateException();
    }

    @Override // defpackage.BE0
    public final Number k() {
        ArrayList arrayList = this.O;
        if (arrayList.size() == 1) {
            return ((BE0) arrayList.get(0)).k();
        }
        throw new IllegalStateException();
    }

    @Override // defpackage.BE0
    public final String l() {
        ArrayList arrayList = this.O;
        if (arrayList.size() == 1) {
            return ((BE0) arrayList.get(0)).l();
        }
        throw new IllegalStateException();
    }

    public final void m(BE0 be0) {
        if (be0 == null) {
            be0 = DE0.O;
        }
        this.O.add(be0);
    }

    public final void n(String str) {
        this.O.add(str == null ? DE0.O : new GE0(str));
    }

    public final BE0 o(int i) {
        return (BE0) this.O.get(i);
    }

    public C8664wE0(int i) {
        this.O = new ArrayList(i);
    }
}
