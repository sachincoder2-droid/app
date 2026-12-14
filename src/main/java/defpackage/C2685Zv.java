package defpackage;

/* JADX INFO: renamed from: Zv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2685Zv extends AbstractC2957aw {
    public final String a;

    public C2685Zv(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2685Zv) && AbstractC2894ag3.b(this.a, ((C2685Zv) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Trace(line="), this.a, ")");
    }
}
