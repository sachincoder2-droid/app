package defpackage;

/* JADX INFO: renamed from: Nq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1419Nq1 implements InterfaceC2043Tq1 {
    public final EnumC0616Fx1 a;

    public C1419Nq1(EnumC0616Fx1 enumC0616Fx1) {
        this.a = enumC0616Fx1;
    }

    @Override // defpackage.InterfaceC2043Tq1
    public final C7095qN2 a() {
        return Y73.e(this);
    }

    @Override // defpackage.InterfaceC2043Tq1
    public final String b() {
        return Y73.c(this);
    }

    @Override // defpackage.InterfaceC2043Tq1
    public final String c() {
        return Y73.b(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1419Nq1) && this.a == ((C1419Nq1) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "KeyUnavailable(state=" + this.a + ")";
    }
}
