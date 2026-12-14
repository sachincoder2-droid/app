package defpackage;

/* JADX INFO: renamed from: sT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7651sT extends AbstractC0834Ia {
    public final String c;

    public C7651sT(String str) {
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7651sT) && AbstractC2894ag3.b(this.c, ((C7651sT) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Unparseable(reason="), this.c, ")");
    }
}
