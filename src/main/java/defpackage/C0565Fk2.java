package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: Fk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0565Fk2 {
    public static final C0565Fk2 d = new C0565Fk2(PU0.g(new C5911ly1("hello", Float.valueOf(0.3f)), new C5911ly1("hey", Float.valueOf(0.5f)), new C5911ly1("wake_up", Float.valueOf(0.5f))));
    public final float a = 0.7f;
    public final boolean b = true;
    public final Map c;

    public C0565Fk2(Map map) {
        this.c = map;
    }

    public final C0461Ek2 a(String str, float f) {
        Float f2 = (Float) this.c.get(AbstractC5868ln2.Z(str, "_maya"));
        float fFloatValue = f2 != null ? f2.floatValue() : this.a;
        boolean z = false;
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            return new C0461Ek2(f, true, false, fFloatValue);
        }
        boolean z2 = f >= fFloatValue;
        if (this.b && !z2) {
            z = true;
        }
        return new C0461Ek2(f, z2, z, fFloatValue);
    }
}
