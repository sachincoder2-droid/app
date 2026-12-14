package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.io.ByteArrayOutputStream;
import java.util.Locale;

/* JADX INFO: renamed from: bf3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3157bf3 {
    public static C5911ly1 a(byte[] bArr) {
        Bitmap bitmapDecodeByteArray;
        C5911ly1 c5911ly1 = null;
        try {
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        } catch (Throwable unused) {
            bitmapDecodeByteArray = null;
        }
        if (bitmapDecodeByteArray == null) {
            return null;
        }
        try {
            int width = bitmapDecodeByteArray.getWidth();
            int height = bitmapDecodeByteArray.getHeight();
            byte[] bArrB = b(bitmapDecodeByteArray);
            if (bArrB != null && width > 0 && height > 0) {
                c5911ly1 = new C5911ly1(bArrB, new C2296Wb2(width, height, "custom", width + "x" + height));
            }
        } catch (Throwable unused2) {
        }
        bitmapDecodeByteArray.recycle();
        return c5911ly1;
    }

    public static byte[] b(Bitmap bitmap) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((bitmap.getWidth() * bitmap.getHeight()) / 4);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 92, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                AbstractC8254uh3.a(byteArrayOutputStream, null);
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(byteArrayOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Bitmap c(Bitmap bitmap, C2296Wb2 c2296Wb2) {
        Rect rect;
        Rect rect2;
        int width = bitmap.getWidth();
        int i = c2296Wb2.d;
        int i2 = c2296Wb2.c;
        if (width == i2 && bitmap.getHeight() == i) {
            return bitmap;
        }
        double width2 = ((double) bitmap.getWidth()) / ((double) bitmap.getHeight());
        double dB = c2296Wb2.b();
        if (Math.abs(width2 - dB) < 0.001d) {
            rect2 = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        } else {
            if (width2 > dB) {
                int height = (int) (((double) bitmap.getHeight()) * dB);
                int width3 = bitmap.getWidth();
                if (height > width3) {
                    height = width3;
                }
                int width4 = (bitmap.getWidth() - height) / 2;
                rect = new Rect(width4, 0, height + width4, bitmap.getHeight());
            } else {
                int width5 = (int) (((double) bitmap.getWidth()) / dB);
                int height2 = bitmap.getHeight();
                if (width5 > height2) {
                    width5 = height2;
                }
                int height3 = bitmap.getHeight() - width5;
                int i3 = i > i2 ? (int) (((double) height3) * 0.35d) : height3 / 2;
                rect = new Rect(0, i3, bitmap.getWidth(), width5 + i3);
            }
            rect2 = rect;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, rect2, new Rect(0, 0, i2, i), new Paint(3));
        return bitmapCreateBitmap;
    }

    public static byte[] d(byte[] bArr, C2296Wb2 c2296Wb2) {
        Bitmap bitmapDecodeByteArray;
        try {
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        } catch (Throwable unused) {
            bitmapDecodeByteArray = null;
        }
        if (bitmapDecodeByteArray == null) {
            return null;
        }
        try {
            Bitmap bitmapC = c(bitmapDecodeByteArray, c2296Wb2);
            byte[] bArrB = b(bitmapC);
            if (bitmapC != bitmapDecodeByteArray) {
                bitmapC.recycle();
            }
            bitmapDecodeByteArray.recycle();
            return bArrB;
        } catch (Throwable unused2) {
            bitmapDecodeByteArray.recycle();
            return null;
        }
    }

    public static final int e(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i >= i2) {
                return i2;
            }
            int i4 = i2 % i3;
            if (i4 < 0) {
                i4 += i3;
            }
            int i5 = i % i3;
            if (i5 < 0) {
                i5 += i3;
            }
            int i6 = (i4 - i5) % i3;
            if (i6 < 0) {
                i6 += i3;
            }
            return i2 - i6;
        }
        if (i3 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        }
        if (i <= i2) {
            return i2;
        }
        int i7 = -i3;
        int i8 = i % i7;
        if (i8 < 0) {
            i8 += i7;
        }
        int i9 = i2 % i7;
        if (i9 < 0) {
            i9 += i7;
        }
        int i10 = (i8 - i9) % i7;
        if (i10 < 0) {
            i10 += i7;
        }
        return i2 + i10;
    }

    public static final int f(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static String g(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt) || (('a' <= cCharAt && cCharAt < 'g') || ('A' <= cCharAt && cCharAt < 'G'))) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt2 = str.charAt(i2);
            if (Character.isLetter(cCharAt2) && (('a' > cCharAt2 || cCharAt2 >= 'g') && ('A' > cCharAt2 || cCharAt2 >= 'G'))) {
                return null;
            }
        }
        if (string.length() != 12) {
            return null;
        }
        return AbstractC6552oM.Q(AbstractC5868ln2.w(2, string.toUpperCase(Locale.ROOT)), ":", null, null, null, 62);
    }
}
