package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CF extends AbstractC3969eh3 {
    public final String a;

    public CF(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CF) && AbstractC2894ag3.b(this.a, ((CF) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Server(code="), this.a, ")");
    }
}
