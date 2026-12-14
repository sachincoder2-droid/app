package defpackage;

/* JADX INFO: renamed from: bf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3155bf1 {
    public final String a = "PrimaryNotEditable";

    public final boolean equals(Object obj) {
        if (obj instanceof C3155bf1) {
            return AbstractC2894ag3.b(this.a, ((C3155bf1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
