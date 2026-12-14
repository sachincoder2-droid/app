package defpackage;

/* JADX INFO: renamed from: zf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9583zf2 extends AbstractC6726p03 {
    public final String b;

    public C9583zf2(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9583zf2) && AbstractC2894ag3.b(this.b, ((C9583zf2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Server(code="), this.b, ")");
    }
}
