package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AC0 extends Xf3 {
    public final CC0 a;

    public AC0(CC0 cc0) {
        this.a = cc0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AC0) && this.a == ((AC0) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Blocked(reason=" + this.a + ")";
    }
}
