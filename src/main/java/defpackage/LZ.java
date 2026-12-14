package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LZ extends MZ {
    public final String a;

    public LZ(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LZ) && AbstractC2894ag3.b(this.a, ((LZ) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("On(via="), this.a, ")");
    }
}
