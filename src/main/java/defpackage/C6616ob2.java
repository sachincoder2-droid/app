package defpackage;

/* JADX INFO: renamed from: ob2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6616ob2 implements InterfaceC6884pb2 {
    public final boolean a;

    public C6616ob2(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6616ob2) && this.a == ((C6616ob2) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "Unverified(clock=" + this.a + ")";
    }
}
