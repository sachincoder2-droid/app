package defpackage;

/* JADX INFO: renamed from: vq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8559vq2 extends AbstractC0069Aq2 {
    public final boolean a;

    public C8559vq2(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8559vq2) && this.a == ((C8559vq2) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "Locked(panelOpen=" + this.a + ")";
    }
}
