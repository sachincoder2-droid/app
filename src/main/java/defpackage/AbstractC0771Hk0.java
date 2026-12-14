package defpackage;

/* JADX INFO: renamed from: Hk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0771Hk0 implements Cloneable {
    public final AbstractC0979Jk0 O;
    public AbstractC0979Jk0 P;

    public AbstractC0771Hk0(AbstractC0979Jk0 abstractC0979Jk0) {
        this.O = abstractC0979Jk0;
        if (abstractC0979Jk0.j()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.P = abstractC0979Jk0.l();
    }

    public final AbstractC0979Jk0 a() {
        AbstractC0979Jk0 abstractC0979Jk0B = b();
        abstractC0979Jk0B.getClass();
        if (AbstractC0979Jk0.i(abstractC0979Jk0B, true)) {
            return abstractC0979Jk0B;
        }
        throw new QG2();
    }

    public final AbstractC0979Jk0 b() {
        if (!this.P.j()) {
            return this.P;
        }
        AbstractC0979Jk0 abstractC0979Jk0 = this.P;
        abstractC0979Jk0.getClass();
        AM1 am1 = AM1.c;
        am1.getClass();
        am1.a(abstractC0979Jk0.getClass()).makeImmutable(abstractC0979Jk0);
        abstractC0979Jk0.k();
        return this.P;
    }

    public final void c() {
        if (this.P.j()) {
            return;
        }
        AbstractC0979Jk0 abstractC0979Jk0L = this.O.l();
        AbstractC0979Jk0 abstractC0979Jk0 = this.P;
        AM1 am1 = AM1.c;
        am1.getClass();
        am1.a(abstractC0979Jk0L.getClass()).mergeFrom(abstractC0979Jk0L, abstractC0979Jk0);
        this.P = abstractC0979Jk0L;
    }

    public final Object clone() {
        AbstractC0771Hk0 abstractC0771Hk0 = (AbstractC0771Hk0) this.O.f(5);
        abstractC0771Hk0.P = b();
        return abstractC0771Hk0;
    }
}
