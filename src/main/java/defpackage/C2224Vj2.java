package defpackage;

/* JADX INFO: renamed from: Vj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2224Vj2 extends AbstractC8070u13 {
    public final String d;

    public C2224Vj2(String str) {
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2224Vj2) && AbstractC2894ag3.b(this.d, ((C2224Vj2) obj).d);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Stopped(text="), this.d, ")");
    }
}
