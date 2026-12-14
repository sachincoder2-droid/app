package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KZ extends MZ {
    public final boolean a;
    public final boolean b;

    public KZ(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KZ)) {
            return false;
        }
        KZ kz = (KZ) obj;
        return this.a == kz.a && this.b == kz.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "NotOn(noNotificationAccess=" + this.a + ", noAccessibility=" + this.b + ")";
    }
}
