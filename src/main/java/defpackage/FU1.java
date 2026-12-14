package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class FU1 {
    public LT1 a;
    public FM1 b;
    public String d;
    public C1622Pp0 e;
    public C6026mO1 g;
    public GU1 h;
    public GU1 i;
    public GU1 j;
    public long k;
    public long l;
    public Z70 m;
    public int c = -1;
    public KA f = new KA(1);

    public static void b(String str, GU1 gu1) {
        if (gu1 != null) {
            if (gu1.U != null) {
                throw new IllegalArgumentException(str.concat(".body != null").toString());
            }
            if (gu1.V != null) {
                throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
            }
            if (gu1.W != null) {
                throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
            }
            if (gu1.X != null) {
                throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
            }
        }
    }

    public final GU1 a() {
        int i = this.c;
        if (i < 0) {
            throw new IllegalStateException(("code < 0: " + this.c).toString());
        }
        LT1 lt1 = this.a;
        if (lt1 == null) {
            throw new IllegalStateException("request == null".toString());
        }
        FM1 fm1 = this.b;
        if (fm1 == null) {
            throw new IllegalStateException("protocol == null".toString());
        }
        String str = this.d;
        if (str != null) {
            return new GU1(lt1, fm1, str, i, this.e, this.f.b(), this.g, this.h, this.i, this.j, this.k, this.l, this.m);
        }
        throw new IllegalStateException("message == null".toString());
    }
}
