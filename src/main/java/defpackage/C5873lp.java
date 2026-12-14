package defpackage;

/* JADX INFO: renamed from: lp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5873lp {
    public final float a;

    public final boolean equals(Object obj) {
        if (obj instanceof C5873lp) {
            return Float.compare(this.a, ((C5873lp) obj).a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.a + ')';
    }
}
