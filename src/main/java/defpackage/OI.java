package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class OI implements QI {
    public final String a;

    public OI(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OI) && AbstractC2894ag3.b(this.a, ((OI) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Done(summary="), this.a, ")");
    }
}
