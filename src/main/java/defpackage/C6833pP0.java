package defpackage;

/* JADX INFO: renamed from: pP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6833pP0 extends AbstractC7904tP0 {
    public final String a;

    public C6833pP0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6833pP0) && AbstractC2894ag3.b(this.a, ((C6833pP0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Blocked(why="), this.a, ")");
    }
}
