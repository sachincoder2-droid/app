package defpackage;

/* JADX INFO: renamed from: mp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6142mp0 implements JJ1 {
    public final X8 a;
    public final InterfaceC2455Xp1 b;
    public long c = 0;

    public C6142mp0(X8 x8, InterfaceC2455Xp1 interfaceC2455Xp1) {
        this.a = x8;
        this.b = interfaceC2455Xp1;
    }

    @Override // defpackage.JJ1
    public final long a(C2765aC0 c2765aC0, long j, EnumC8144uI0 enumC8144uI0, long j2) {
        long jA = this.b.a();
        if (!R73.g(jA)) {
            jA = this.c;
        }
        this.c = jA;
        return WB0.c(WB0.c(Kf3.a(c2765aC0.a, c2765aC0.b), Kf3.j(jA)), this.a.a(j2, 0L, enumC8144uI0));
    }
}
