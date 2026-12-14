package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class R10 extends S10 {
    public final String a;

    public R10(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof R10) && AbstractC2894ag3.b(this.a, ((R10) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Written(body="), this.a, ")");
    }
}
