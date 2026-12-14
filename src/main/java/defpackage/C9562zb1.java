package defpackage;

/* JADX INFO: renamed from: zb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9562zb1 extends R03 {
    public final boolean b;

    public C9562zb1(boolean z) {
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9562zb1) && this.b == ((C9562zb1) obj).b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b);
    }

    public final String toString() {
        return PU1.e(new StringBuilder("Gender(feminine="), this.b, ")");
    }
}
