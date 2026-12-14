package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PI implements QI {
    public final String a;

    public PI(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PI) && AbstractC2894ag3.b(this.a, ((PI) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Failed(why="), this.a, ")");
    }
}
