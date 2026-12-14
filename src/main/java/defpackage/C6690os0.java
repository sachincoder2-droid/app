package defpackage;

/* JADX INFO: renamed from: os0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6690os0 extends AbstractC6958ps0 {
    public final String a;

    public C6690os0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6690os0) && AbstractC2894ag3.b(this.a, ((C6690os0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Unresolved(why="), this.a, ")");
    }
}
