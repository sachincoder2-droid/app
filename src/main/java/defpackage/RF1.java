package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RF1 extends SF1 {
    public final String a;

    public RF1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RF1) && AbstractC2894ag3.b(this.a, ((RF1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Refused(why="), this.a, ")");
    }
}
