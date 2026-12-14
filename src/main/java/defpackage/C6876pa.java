package defpackage;

import android.util.Size;
import java.util.Comparator;

/* JADX INFO: renamed from: pa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6876pa implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ C6876pa(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                C6477o42 c6477o42 = (C6477o42) obj2;
                C5137j42 c5137j42 = ((C6477o42) obj).d;
                C8352v42 c8352v42 = C7548s42.n;
                Object objValueOf = c5137j42.O.get(c8352v42);
                if (objValueOf == null) {
                    objValueOf = Float.valueOf(0.0f);
                }
                float fFloatValue = ((Number) objValueOf).floatValue();
                Object objValueOf2 = c6477o42.d.O.get(c8352v42);
                if (objValueOf2 == null) {
                    objValueOf2 = Float.valueOf(0.0f);
                }
                return Integer.valueOf(Float.compare(fFloatValue, ((Number) objValueOf2).floatValue())).intValue();
            case 1:
                return AbstractC2894ag3.c(((BD0) obj).b, ((BD0) obj2).b);
            case 2:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    byte b2 = bArr2[i];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 3:
                C5911ly1 c5911ly1 = (C5911ly1) obj;
                C5911ly1 c5911ly2 = (C5911ly1) obj2;
                return (((Number) c5911ly1.P).intValue() - ((Number) c5911ly1.O).intValue()) - (((Number) c5911ly2.P).intValue() - ((Number) c5911ly2.O).intValue());
            case 4:
                HI0 hi0 = (HI0) obj;
                HI0 hi1 = (HI0) obj2;
                float f = hi0.l0.r.n0;
                float f2 = hi1.l0.r.n0;
                return f == f2 ? AbstractC2894ag3.c(hi0.t(), hi1.t()) : Float.compare(f, f2);
            case 5:
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
            default:
                return ((C0358Dl) obj).a.compareTo(((C0358Dl) obj2).a);
        }
    }
}
