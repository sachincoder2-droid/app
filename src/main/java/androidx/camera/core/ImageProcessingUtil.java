package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import defpackage.C0511Ex0;
import defpackage.C7937tX1;
import defpackage.C8045tw0;
import defpackage.InterfaceC1446Nx0;
import defpackage.InterfaceC1654Px0;
import defpackage.Re3;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class ImageProcessingUtil {
    public static int a;

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static void a(InterfaceC1446Nx0 interfaceC1446Nx0) {
        if (g(interfaceC1446Nx0)) {
            int iB = interfaceC1446Nx0.b();
            int iA = interfaceC1446Nx0.a();
            int iF = interfaceC1446Nx0.k()[0].F();
            int iF2 = interfaceC1446Nx0.k()[1].F();
            int iF3 = interfaceC1446Nx0.k()[2].F();
            int iE = interfaceC1446Nx0.k()[0].E();
            int iE2 = interfaceC1446Nx0.k()[1].E();
            nativeShiftPixel(interfaceC1446Nx0.k()[0].A(), iF, interfaceC1446Nx0.k()[1].A(), iF2, interfaceC1446Nx0.k()[2].A(), iF3, iE, iE2, iB, iA, iE, iE2, iE2);
        }
    }

    public static InterfaceC1446Nx0 b(C7937tX1 c7937tX1, byte[] bArr) {
        Re3.c(c7937tX1.k() == 256);
        bArr.getClass();
        Surface surfaceC = c7937tX1.c();
        surfaceC.getClass();
        if (nativeWriteJpegToSurface(bArr, surfaceC) != 0) {
            return null;
        }
        return c7937tX1.h();
    }

    public static Bitmap c(InterfaceC1446Nx0 interfaceC1446Nx0) {
        if (interfaceC1446Nx0.h() != 35) {
            throw new IllegalArgumentException("Input image format must be YUV_420_888");
        }
        int iB = interfaceC1446Nx0.b();
        int iA = interfaceC1446Nx0.a();
        int iF = interfaceC1446Nx0.k()[0].F();
        int iF2 = interfaceC1446Nx0.k()[1].F();
        int iF3 = interfaceC1446Nx0.k()[2].F();
        int iE = interfaceC1446Nx0.k()[0].E();
        int iE2 = interfaceC1446Nx0.k()[1].E();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(interfaceC1446Nx0.b(), interfaceC1446Nx0.a(), Bitmap.Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(interfaceC1446Nx0.k()[0].A(), iF, interfaceC1446Nx0.k()[1].A(), iF2, interfaceC1446Nx0.k()[2].A(), iF3, iE, iE2, bitmapCreateBitmap, bitmapCreateBitmap.getRowBytes(), iB, iA) == 0) {
            return bitmapCreateBitmap;
        }
        throw new UnsupportedOperationException("YUV to RGB conversion failed");
    }

    public static C8045tw0 d(InterfaceC1446Nx0 interfaceC1446Nx0, InterfaceC1654Px0 interfaceC1654Px0, ByteBuffer byteBuffer, int i, boolean z) {
        if (!g(interfaceC1446Nx0)) {
            return null;
        }
        System.currentTimeMillis();
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            return null;
        }
        Surface surfaceC = interfaceC1654Px0.c();
        int iB = interfaceC1446Nx0.b();
        int iA = interfaceC1446Nx0.a();
        int iF = interfaceC1446Nx0.k()[0].F();
        int iF2 = interfaceC1446Nx0.k()[1].F();
        int iF3 = interfaceC1446Nx0.k()[2].F();
        int iE = interfaceC1446Nx0.k()[0].E();
        int iE2 = interfaceC1446Nx0.k()[1].E();
        if (nativeConvertAndroid420ToABGR(interfaceC1446Nx0.k()[0].A(), iF, interfaceC1446Nx0.k()[1].A(), iF2, interfaceC1446Nx0.k()[2].A(), iF3, iE, iE2, surfaceC, byteBuffer, iB, iA, z ? iE : 0, z ? iE2 : 0, z ? iE2 : 0, i) != 0) {
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            Locale locale = Locale.US;
            System.currentTimeMillis();
            a++;
        }
        InterfaceC1446Nx0 interfaceC1446Nx0H = interfaceC1654Px0.h();
        if (interfaceC1446Nx0H == null) {
            return null;
        }
        C8045tw0 c8045tw0 = new C8045tw0(interfaceC1446Nx0H);
        c8045tw0.c(new C0511Ex0(interfaceC1446Nx0H, interfaceC1446Nx0, 0));
        return c8045tw0;
    }

    public static void e(Bitmap bitmap, ByteBuffer byteBuffer, int i) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    public static void f(Bitmap bitmap, ByteBuffer byteBuffer, int i) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    public static boolean g(InterfaceC1446Nx0 interfaceC1446Nx0) {
        return interfaceC1446Nx0.h() == 35 && interfaceC1446Nx0.k().length == 3;
    }

    public static C8045tw0 h(InterfaceC1446Nx0 interfaceC1446Nx0, InterfaceC1654Px0 interfaceC1654Px0, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i) {
        if (!g(interfaceC1446Nx0)) {
            return null;
        }
        if ((i == 0 || i == 90 || i == 180 || i == 270) && i > 0) {
            int iB = interfaceC1446Nx0.b();
            int iA = interfaceC1446Nx0.a();
            int iF = interfaceC1446Nx0.k()[0].F();
            int iF2 = interfaceC1446Nx0.k()[1].F();
            int iF3 = interfaceC1446Nx0.k()[2].F();
            int iE = interfaceC1446Nx0.k()[1].E();
            Image imageDequeueInputImage = imageWriter.dequeueInputImage();
            if (imageDequeueInputImage != null && nativeRotateYUV(interfaceC1446Nx0.k()[0].A(), iF, interfaceC1446Nx0.k()[1].A(), iF2, interfaceC1446Nx0.k()[2].A(), iF3, iE, imageDequeueInputImage.getPlanes()[0].getBuffer(), imageDequeueInputImage.getPlanes()[0].getRowStride(), imageDequeueInputImage.getPlanes()[0].getPixelStride(), imageDequeueInputImage.getPlanes()[1].getBuffer(), imageDequeueInputImage.getPlanes()[1].getRowStride(), imageDequeueInputImage.getPlanes()[1].getPixelStride(), imageDequeueInputImage.getPlanes()[2].getBuffer(), imageDequeueInputImage.getPlanes()[2].getRowStride(), imageDequeueInputImage.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, iB, iA, i) == 0) {
                imageWriter.queueInputImage(imageDequeueInputImage);
                InterfaceC1446Nx0 interfaceC1446Nx0H = interfaceC1654Px0.h();
                if (interfaceC1446Nx0H == null) {
                    return null;
                }
                C8045tw0 c8045tw0 = new C8045tw0(interfaceC1446Nx0H);
                c8045tw0.c(new C0511Ex0(interfaceC1446Nx0H, interfaceC1446Nx0, 1));
                return c8045tw0;
            }
        }
        return null;
    }

    public static void i(byte[] bArr, Surface surface) {
        surface.getClass();
        nativeWriteJpegToSurface(bArr, surface);
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, Surface surface, ByteBuffer byteBuffer4, int i6, int i7, int i8, int i9, int i10, int i11);

    private static native int nativeConvertAndroid420ToBitmap(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, Bitmap bitmap, int i6, int i7, int i8);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i, int i2, int i3, int i4, boolean z);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, ByteBuffer byteBuffer4, int i5, int i6, ByteBuffer byteBuffer5, int i7, int i8, ByteBuffer byteBuffer6, int i9, int i10, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i11, int i12, int i13);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);
}
