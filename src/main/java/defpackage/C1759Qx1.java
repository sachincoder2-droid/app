package defpackage;

/* JADX INFO: renamed from: Qx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1759Qx1 implements InterfaceC7068qH {
    public final Class a;

    public C1759Qx1(Class cls) {
        this.a = cls;
    }

    @Override // defpackage.InterfaceC7068qH
    public final Class a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1759Qx1) {
            if (AbstractC2894ag3.b(this.a, ((C1759Qx1) obj).a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString() + " (Kotlin reflection is not available)";
    }
}
