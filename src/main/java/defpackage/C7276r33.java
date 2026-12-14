package defpackage;

/* JADX INFO: renamed from: r33, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7276r33 {
    public final Object a;
    public final int b;

    public C7276r33(Object obj, int i) {
        this.a = obj;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7276r33)) {
            return false;
        }
        C7276r33 c7276r33 = (C7276r33) obj;
        return this.a == c7276r33.a && this.b == c7276r33.b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.a) * 65535) + this.b;
    }
}
