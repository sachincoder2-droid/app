package defpackage;

/* JADX INFO: renamed from: yb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9294yb1 extends N03 {
    public final boolean d;

    public C9294yb1(boolean z) {
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9294yb1) && this.d == ((C9294yb1) obj).d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d);
    }

    public final String toString() {
        return "Weaker(owner=" + this.d + ")";
    }
}
