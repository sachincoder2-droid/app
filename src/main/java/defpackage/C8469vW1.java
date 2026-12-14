package defpackage;

/* JADX INFO: renamed from: vW1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8469vW1 extends Qg3 {
    public final C7397rW1 a;

    public C8469vW1(C7397rW1 c7397rW1) {
        this.a = c7397rW1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8469vW1) && AbstractC2894ag3.b(this.a, ((C8469vW1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Applied(move=" + this.a + ")";
    }
}
