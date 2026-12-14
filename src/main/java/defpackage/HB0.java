package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HB0 extends OB0 {
    public final boolean a;

    public HB0(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HB0) && this.a == ((HB0) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "ConfirmFirst(shown=" + this.a + ")";
    }
}
