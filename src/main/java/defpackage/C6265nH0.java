package defpackage;

/* JADX INFO: renamed from: nH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6265nH0 extends Hg3 {
    public final String b;

    public C6265nH0(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6265nH0) && AbstractC2894ag3.b(this.b, ((C6265nH0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Refused(why="), this.b, ")");
    }
}
