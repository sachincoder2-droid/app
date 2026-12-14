package defpackage;

/* JADX INFO: renamed from: zS0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9524zS0 extends AbstractC7188qi3 {
    public final String b;

    public C9524zS0(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9524zS0) && AbstractC2894ag3.b(this.b, ((C9524zS0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Server(code="), this.b, ")");
    }
}
