package defpackage;

/* JADX INFO: renamed from: cQ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3356cQ0 implements InterfaceC5765lQ0 {
    public final boolean a;

    public C3356cQ0(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3356cQ0) && this.a == ((C3356cQ0) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "NeedsPermission(screenOpened=" + this.a + ")";
    }
}
