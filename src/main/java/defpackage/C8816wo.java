package defpackage;

/* JADX INFO: renamed from: wo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8816wo extends AbstractC9352yo {
    public final String a;

    public C8816wo(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8816wo) && AbstractC2894ag3.b(this.a, ((C8816wo) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Error(message="), this.a, ")");
    }
}
