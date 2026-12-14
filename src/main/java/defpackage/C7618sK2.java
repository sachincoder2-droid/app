package defpackage;

/* JADX INFO: renamed from: sK2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7618sK2 implements InterfaceC8422vK2 {
    public final String a;

    public C7618sK2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7618sK2) && AbstractC2894ag3.b(this.a, ((C7618sK2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Failed(why="), this.a, ")");
    }
}
