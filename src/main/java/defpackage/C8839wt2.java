package defpackage;

/* JADX INFO: renamed from: wt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8839wt2 extends N73 {
    public final boolean b;

    public C8839wt2(boolean z) {
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8839wt2) && this.b == ((C8839wt2) obj).b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b);
    }

    public final String toString() {
        return "Select(ours=" + this.b + ")";
    }
}
