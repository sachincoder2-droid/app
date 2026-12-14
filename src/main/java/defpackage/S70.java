package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class S70 extends AbstractC3548d73 {
    public final String c;

    public S70(String str) {
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof S70) && AbstractC2894ag3.b(this.c, ((S70) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Skip(reason="), this.c, ")");
    }
}
