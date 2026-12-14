package defpackage;

/* JADX INFO: renamed from: uS2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8186uS2 extends AbstractC9258yS2 {
    public final String a;

    public C8186uS2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8186uS2) && AbstractC2894ag3.b(this.a, ((C8186uS2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NotHtml(contentType="), this.a, ")");
    }
}
