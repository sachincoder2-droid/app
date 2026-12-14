package defpackage;

/* JADX INFO: renamed from: kS2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5507kS2 extends AbstractC3429cg3 {
    public final String c;

    public C5507kS2(String str) {
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5507kS2) && AbstractC2894ag3.b(this.c, ((C5507kS2) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Refused(why="), this.c, ")");
    }
}
