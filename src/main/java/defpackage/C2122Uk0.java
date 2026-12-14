package defpackage;

/* JADX INFO: renamed from: Uk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2122Uk0 implements InterfaceC3455cm2 {
    public final BJ2 a;
    public final C2272Vv2 b;

    public C2122Uk0(BJ2 bj2, C2272Vv2 c2272Vv2) {
        this.a = bj2;
        this.b = c2272Vv2;
    }

    @Override // defpackage.InterfaceC3455cm2
    public final boolean a(Exception exc) {
        this.b.c(exc);
        return true;
    }

    @Override // defpackage.InterfaceC3455cm2
    public final boolean b(C4791hm c4791hm) {
        if (c4791hm.b != 4 || this.a.a(c4791hm)) {
            return false;
        }
        String str = c4791hm.c;
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        this.b.b(new C2021Tl(c4791hm.e, c4791hm.f, str));
        return true;
    }
}
