package defpackage;

/* JADX INFO: renamed from: Yo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2556Yo2 extends U63 {
    public final String c;

    public C2556Yo2(String str) {
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2556Yo2) && AbstractC2894ag3.b(this.c, ((C2556Yo2) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NoPack(why="), this.c, ")");
    }
}
