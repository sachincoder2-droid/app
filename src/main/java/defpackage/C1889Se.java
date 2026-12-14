package defpackage;

/* JADX INFO: renamed from: Se, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1889Se {
    public final String a;

    public C1889Se(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1889Se) && AbstractC2894ag3.b(this.a, ((C1889Se) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Ok(path="), this.a, ")");
    }
}
