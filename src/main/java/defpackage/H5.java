package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class H5 implements K5 {
    public final String a;

    public H5(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof H5) && AbstractC2894ag3.b(this.a, ((H5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("GiveUp(message="), this.a, ")");
    }
}
