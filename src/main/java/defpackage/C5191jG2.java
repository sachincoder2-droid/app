package defpackage;

/* JADX INFO: renamed from: jG2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5191jG2 {
    public final AbstractC7442rg0 a;
    public final C1794Rg0 b;
    public final int c;
    public final int d;
    public final Object e;

    public C5191jG2(AbstractC7442rg0 abstractC7442rg0, C1794Rg0 c1794Rg0, int i, int i2, Object obj) {
        this.a = abstractC7442rg0;
        this.b = c1794Rg0;
        this.c = i;
        this.d = i2;
        this.e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5191jG2)) {
            return false;
        }
        C5191jG2 c5191jG2 = (C5191jG2) obj;
        return AbstractC2894ag3.b(this.a, c5191jG2.a) && AbstractC2894ag3.b(this.b, c5191jG2.b) && C1378Ng0.a(this.c, c5191jG2.c) && C1482Og0.a(this.d, c5191jG2.d) && AbstractC2894ag3.b(this.e, c5191jG2.e);
    }

    public final int hashCode() {
        AbstractC7442rg0 abstractC7442rg0 = this.a;
        int iQ = AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, (((abstractC7442rg0 == null ? 0 : abstractC7442rg0.hashCode()) * 31) + this.b.O) * 31, 31), 31);
        Object obj = this.e;
        return iQ + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        return "TypefaceRequest(fontFamily=" + this.a + ", fontWeight=" + this.b + ", fontStyle=" + ((Object) C1378Ng0.b(this.c)) + ", fontSynthesis=" + ((Object) C1482Og0.b(this.d)) + ", resourceLoaderCacheKey=" + this.e + ')';
    }
}
