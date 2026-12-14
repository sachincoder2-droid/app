package defpackage;

/* JADX INFO: renamed from: cy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3502cy1 extends AbstractC7951ta3 {
    public final String a;

    public C3502cy1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3502cy1) && AbstractC2894ag3.b(this.a, ((C3502cy1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Malformed(why="), this.a, ")");
    }
}
