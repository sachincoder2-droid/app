package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class QV2 {
    public final ZA2 a;
    public final ZA2 b;

    public QV2(ZA2 za2, boolean z, float f) {
        if (!z) {
            this.a = ZA2.b(za2, C8427vM.b(0.86f, AbstractC7766st1.h), 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
            this.b = ZA2.b(za2, AbstractC7766st1.d, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
            return;
        }
        Float fValueOf = Float.valueOf(0.12f);
        long j = AbstractC7766st1.g;
        C5911ly1 c5911ly1 = new C5911ly1(fValueOf, new C8427vM(j));
        C5911ly1 c5911ly2 = new C5911ly1(Float.valueOf(0.6f), new C8427vM(AbstractC7766st1.h));
        Float fValueOf2 = Float.valueOf(1.0f);
        long j2 = AbstractC7766st1.c;
        this.a = ZA2.a(za2, C0675Gm0.e0(new C5911ly1[]{c5911ly1, c5911ly2, new C5911ly1(fValueOf2, new C8427vM(j2))}, 0.0f, 14), new B92(f, C8427vM.b(0.45f, j2), 0L));
        this.b = ZA2.a(za2, C0675Gm0.e0(new C5911ly1[]{new C5911ly1(Float.valueOf(0.1f), new C8427vM(j)), new C5911ly1(Float.valueOf(0.45f), new C8427vM(AbstractC7766st1.d)), new C5911ly1(Float.valueOf(1.0f), new C8427vM(j2))}, 0.0f, 14), new B92(f, C8427vM.b(0.75f, j2), 0L));
    }
}
