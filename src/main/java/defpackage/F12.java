package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class F12 extends H12 {
    public final String a;

    public F12(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof F12) && AbstractC2894ag3.b(this.a, ((F12) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Failed(reason="), this.a, ")");
    }
}
