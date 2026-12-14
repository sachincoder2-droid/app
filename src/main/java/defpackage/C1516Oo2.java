package defpackage;

/* JADX INFO: renamed from: Oo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1516Oo2 extends O63 {
    public final String c;

    public C1516Oo2(String str) {
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1516Oo2) && AbstractC2894ag3.b(this.c, ((C1516Oo2) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Silent(note="), this.c, ")");
    }
}
