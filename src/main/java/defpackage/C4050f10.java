package defpackage;

/* JADX INFO: renamed from: f10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4050f10 extends AbstractC4318g10 {
    public final String c;

    public C4050f10(String str) {
        super(false, "unreachable");
        this.c = str;
    }

    @Override // defpackage.AbstractC4318g10
    public final String a() {
        return NK.h(new StringBuilder("Badlav likhne wala model abhi jawab nahi de paaya, isliye '"), this.c, "' waisa ka waisa hai, kuch nahi badla. Thodi der baad dobara try karo, ya Boss poora naya text bolein to content me bhejo.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4050f10) && AbstractC2894ag3.b(this.c, ((C4050f10) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("WriterFailed(fileName="), this.c, ")");
    }
}
