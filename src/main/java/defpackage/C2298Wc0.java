package defpackage;

/* JADX INFO: renamed from: Wc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2298Wc0 extends AbstractC2402Xc0 {
    public final String a;

    public C2298Wc0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2298Wc0) && AbstractC2894ag3.b(this.a, ((C2298Wc0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Ok(answer="), this.a, ")");
    }
}
