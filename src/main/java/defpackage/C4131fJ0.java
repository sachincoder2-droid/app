package defpackage;

/* JADX INFO: renamed from: fJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4131fJ0 implements LJ0 {
    public final DJ0 a;

    public C4131fJ0(DJ0 dj0) {
        this.a = dj0;
    }

    @Override // defpackage.LJ0
    public final int a() {
        return this.a.g().j;
    }

    @Override // defpackage.LJ0
    public final int b() {
        return ((C7612sJ0) AbstractC6552oM.R(this.a.g().g)).a;
    }

    @Override // defpackage.LJ0
    public final boolean c() {
        return !this.a.g().g.isEmpty();
    }

    @Override // defpackage.LJ0
    public final void d() {
        HI0 hi0 = this.a.h;
        if (hi0 != null) {
            hi0.k();
        }
    }

    @Override // defpackage.LJ0
    public final int e() {
        return this.a.b.a();
    }
}
