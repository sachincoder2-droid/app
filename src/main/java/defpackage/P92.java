package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class P92 {
    public final boolean a;

    public P92(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof P92) && this.a == ((P92) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return PU1.e(new StringBuilder("WhatsApp(business="), this.a, ")");
    }
}
