package defpackage;

/* JADX INFO: renamed from: uK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8151uK extends AbstractC8687wK {
    public final String a;

    public C8151uK(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8151uK) && AbstractC2894ag3.b(this.a, ((C8151uK) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Failed(why="), this.a, ")");
    }
}
