package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.Image;
import androidx.camera.core.ImageProcessingUtil;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: Nx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1446Nx0 extends AutoCloseable {
    Image L();

    int a();

    int b();

    int h();

    LW1[] k();

    InterfaceC9389yx0 p();

    default Bitmap z() {
        int iH = h();
        if (iH == 1) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(b(), a(), Bitmap.Config.ARGB_8888);
            k()[0].A().rewind();
            ImageProcessingUtil.f(bitmapCreateBitmap, k()[0].A(), k()[0].F());
            return bitmapCreateBitmap;
        }
        if (iH == 35) {
            return ImageProcessingUtil.c(this);
        }
        if (iH != 256) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + h() + ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
        }
        if (h() != 256) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + h());
        }
        ByteBuffer byteBufferA = k()[0].A();
        int iCapacity = byteBufferA.capacity();
        byte[] bArr = new byte[iCapacity];
        byteBufferA.rewind();
        byteBufferA.get(bArr);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iCapacity, null);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        throw new UnsupportedOperationException("Decode jpeg byte array failed");
    }
}
