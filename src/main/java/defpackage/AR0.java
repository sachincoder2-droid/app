package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AR0 extends DR0 {
    public final String a;

    public AR0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AR0) && AbstractC2894ag3.b(this.a, ((AR0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Refused(detail="), this.a, ")");
    }
}
