package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: pq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6950pq0 {
    public final int a;
    public final EnumC7218qq0 b;
    public final float c;
    public final int d;
    public final boolean e;
    public final int f;
    public final float g;

    public C6950pq0(int i, EnumC7218qq0 enumC7218qq0, float f, int i2, boolean z, int i3, float f2, int i4) {
        z = (i4 & 16) != 0 ? false : z;
        i3 = (i4 & 32) != 0 ? 0 : i3;
        f2 = (i4 & 64) != 0 ? Float.NaN : f2;
        this.a = i;
        this.b = enumC7218qq0;
        this.c = f;
        this.d = i2;
        this.e = z;
        this.f = i3;
        this.g = f2;
    }

    public final String a() {
        InterfaceC0139Bi0 interfaceC0139Bi0 = AbstractC7753sq0.a;
        int iC = AbstractC0094Ax.C(this.a);
        EnumC7218qq0 enumC7218qq0 = this.b;
        if (iC != 0) {
            if (iC == 1) {
                return enumC7218qq0 == EnumC7218qq0.R ? "[user ro raha lagta hai, kuch bola nahi]" : "[user ro raha lagta hai]";
            }
            throw new C6288nN();
        }
        int iOrdinal = enumC7218qq0.ordinal();
        if (iOrdinal == 0) {
            return "[user hansa: baat se pehle]";
        }
        if (iOrdinal == 1) {
            return "[user hansa: baat ke beech]";
        }
        if (iOrdinal == 2) {
            return "[user hansa: baat ke baad]";
        }
        if (iOrdinal == 3) {
            return "[user hansa, kuch bola nahi]";
        }
        if (iOrdinal == 4) {
            return "[user hansa jab tum bol rahi thi]";
        }
        throw new C6288nN();
    }

    public final String toString() {
        String str;
        String string;
        int i = this.a;
        if (i == 1) {
            str = "LAUGH";
        } else {
            if (i != 2) {
                throw null;
            }
            str = "CRY";
        }
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        String lowerCase2 = this.b.name().toLowerCase(locale);
        String str2 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(this.c)}, 1));
        float f = this.g;
        if (Float.isNaN(f)) {
            string = "";
        } else {
            StringBuilder sbB = AbstractC2868ab2.b(" head=", String.format(locale, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1)), " by_head=");
            sbB.append(this.f);
            string = sbB.toString();
        }
        String str3 = this.e ? " by=syllables" : "";
        StringBuilder sbC = AbstractC2868ab2.c(lowerCase, "/", lowerCase2, " peak=", str2);
        sbC.append(" n=");
        sbC.append(this.d);
        sbC.append(string);
        sbC.append(str3);
        return sbC.toString();
    }
}
