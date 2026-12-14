package defpackage;

/* JADX INFO: renamed from: Vp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2246Vp0 {
    public final int a = 0;

    public final boolean equals(Object obj) {
        if (obj instanceof C2246Vp0) {
            return this.a == ((C2246Vp0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i = this.a;
        if (i == 0) {
            return "LongPress";
        }
        return i == 9 ? "TextHandleMove" : "Invalid";
    }
}
