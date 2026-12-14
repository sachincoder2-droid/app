package defpackage;

/* JADX INFO: renamed from: Rv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1856Rv2 implements InterfaceC8230ud {
    public final InterfaceC4137fK2 a;
    public final UF2 b;
    public final Object c;
    public final Object d;
    public final AbstractC0430Ed e;
    public final AbstractC0430Ed f;
    public final AbstractC0430Ed g;
    public long h;
    public AbstractC0430Ed i;

    public C1856Rv2(InterfaceC9302yd interfaceC9302yd, UF2 uf2, Object obj, Object obj2, AbstractC0430Ed abstractC0430Ed) {
        this.a = interfaceC9302yd.a(uf2);
        this.b = uf2;
        this.c = obj2;
        this.d = obj;
        this.e = (AbstractC0430Ed) uf2.a.k(obj);
        InterfaceC0139Bi0 interfaceC0139Bi0 = uf2.a;
        this.f = (AbstractC0430Ed) interfaceC0139Bi0.k(obj2);
        this.g = abstractC0430Ed != null ? Ma3.l(abstractC0430Ed) : ((AbstractC0430Ed) interfaceC0139Bi0.k(obj)).c();
        this.h = -1L;
    }

    @Override // defpackage.InterfaceC8230ud
    public final boolean a() {
        return this.a.a();
    }

    @Override // defpackage.InterfaceC8230ud
    public final Object b(long j) {
        if (g(j)) {
            return this.c;
        }
        AbstractC0430Ed abstractC0430EdT = this.a.t(j, this.e, this.f, this.g);
        int iB = abstractC0430EdT.b();
        for (int i = 0; i < iB; i++) {
            if (!(!Float.isNaN(abstractC0430EdT.a(i)))) {
                throw new IllegalStateException("AnimationVector cannot contain a NaN. " + abstractC0430EdT + ". Animation: " + this + ", playTimeNanos: " + j);
            }
        }
        return this.b.b.k(abstractC0430EdT);
    }

    @Override // defpackage.InterfaceC8230ud
    public final long c() {
        if (this.h < 0) {
            this.h = this.a.b(this.e, this.f, this.g);
        }
        return this.h;
    }

    @Override // defpackage.InterfaceC8230ud
    public final UF2 d() {
        return this.b;
    }

    @Override // defpackage.InterfaceC8230ud
    public final Object e() {
        return this.c;
    }

    @Override // defpackage.InterfaceC8230ud
    public final AbstractC0430Ed f(long j) {
        if (!g(j)) {
            return this.a.r(j, this.e, this.f, this.g);
        }
        AbstractC0430Ed abstractC0430Ed = this.i;
        if (abstractC0430Ed != null) {
            return abstractC0430Ed;
        }
        AbstractC0430Ed abstractC0430EdU = this.a.u(this.e, this.f, this.g);
        this.i = abstractC0430EdU;
        return abstractC0430EdU;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.d + " -> " + this.c + ",initial velocity: " + this.g + ", duration: " + (c() / 1000000) + " ms,animationSpec: " + this.a;
    }
}
