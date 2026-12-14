package defpackage;

import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: Fc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0530Fc {
    public final XmlPullParser a;
    public int b = 0;
    public final AW2 c = new AW2(13);

    public C0530Fc(XmlResourceParser xmlResourceParser) {
        this.a = xmlResourceParser;
    }

    public final float a(TypedArray typedArray, String str, int i, float f) {
        if (AbstractC6622oc3.j(this.a, str)) {
            f = typedArray.getFloat(i, f);
        }
        b(typedArray.getChangingConfigurations());
        return f;
    }

    public final void b(int i) {
        this.b = i | this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0530Fc)) {
            return false;
        }
        C0530Fc c0530Fc = (C0530Fc) obj;
        return AbstractC2894ag3.b(this.a, c0530Fc.a) && this.b == c0530Fc.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb.append(this.a);
        sb.append(", config=");
        return AbstractC3708dj.k(sb, this.b, ')');
    }
}
