package defpackage;

/* JADX INFO: renamed from: Fi1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0556Fi1 extends AbstractC0660Gi1 {
    public final String a;

    public C0556Fi1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0556Fi1) && AbstractC2894ag3.b(this.a, ((C0556Fi1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Failed(why="), this.a, ")");
    }
}
