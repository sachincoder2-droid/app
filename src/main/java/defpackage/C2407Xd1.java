package defpackage;

/* JADX INFO: renamed from: Xd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2407Xd1 extends AbstractC2511Yd1 {
    public final String a;

    public C2407Xd1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2407Xd1) && AbstractC2894ag3.b(this.a, ((C2407Xd1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Ok(text="), this.a, ")");
    }
}
