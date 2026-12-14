package defpackage;

/* JADX INFO: renamed from: kK0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5473kK0 implements LJ0 {
    public final C9224yK0 a;
    public final int b;

    public C5473kK0(C9224yK0 c9224yK0, int i) {
        this.a = c9224yK0;
        this.b = i;
    }

    @Override // defpackage.LJ0
    public final int a() {
        return this.a.h().m;
    }

    @Override // defpackage.LJ0
    public final int b() {
        return Math.min(a() - 1, ((C7616sK0) AbstractC6552oM.R(this.a.h().j)).a + this.b);
    }

    @Override // defpackage.LJ0
    public final boolean c() {
        return !this.a.h().j.isEmpty();
    }

    @Override // defpackage.LJ0
    public final void d() {
        HI0 hi0 = this.a.k;
        if (hi0 != null) {
            hi0.k();
        }
    }

    @Override // defpackage.LJ0
    public final int e() {
        return Math.max(0, this.a.d.a() - this.b);
    }
}
