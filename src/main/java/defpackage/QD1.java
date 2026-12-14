package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class QD1 implements SD1 {
    public final String a;

    public QD1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QD1) && AbstractC2894ag3.b(this.a, ((QD1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Unavailable(why="), this.a, ")");
    }
}
