package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EJ1 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof EJ1) {
            return this.a == ((EJ1) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return "PointerKeyboardModifiers(packedValue=" + this.a + ')';
    }
}
