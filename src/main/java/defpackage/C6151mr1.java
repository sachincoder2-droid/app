package defpackage;

/* JADX INFO: renamed from: mr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6151mr1 implements InterfaceC6955pr1 {
    public final String a;

    public C6151mr1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6151mr1) && AbstractC2894ag3.b(this.a, ((C6151mr1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Incomplete(detail="), this.a, ")");
    }
}
