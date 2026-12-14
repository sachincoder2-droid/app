package defpackage;

/* JADX INFO: renamed from: bQ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3089bQ0 implements InterfaceC5765lQ0 {
    public final C1058Ke a;

    public C3089bQ0(C1058Ke c1058Ke) {
        this.a = c1058Ke;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3089bQ0) && AbstractC2894ag3.b(this.a, ((C3089bQ0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Installed(archive=" + this.a + ")";
    }
}
