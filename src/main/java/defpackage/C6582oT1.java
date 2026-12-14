package defpackage;

/* JADX INFO: renamed from: oT1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6582oT1 extends AbstractC9589zg3 {
    public final String c;

    public C6582oT1(String str) {
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6582oT1) && AbstractC2894ag3.b(this.c, ((C6582oT1) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Use(chat="), this.c, ")");
    }
}
