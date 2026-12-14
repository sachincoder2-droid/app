package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class I00 extends J00 {
    public final String a;

    public I00(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof I00) && AbstractC2894ag3.b(this.a, ((I00) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Text(content="), this.a, ")");
    }
}
