package defpackage;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageReader;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class OZ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C8711wQ U;
    public final /* synthetic */ ImageReader V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ float Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OZ1(C8711wQ c8711wQ, ImageReader imageReader, int i, int i2, int i3, float f, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c8711wQ;
        this.V = imageReader;
        this.W = i;
        this.X = i2;
        this.Y = i3;
        this.Z = f;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((OZ1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        OZ1 oz1 = new OZ1(this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
        oz1.T = obj;
        return oz1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            wu = (WU) this.T;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wu = (WU) this.T;
            Gg3.i(obj);
        }
        while (AbstractC8746wY2.j(wu)) {
            boolean z = DI2.g.d;
            C8711wQ c8711wQ = this.U;
            ImageReader imageReader = this.V;
            int i2 = this.W;
            int i3 = this.X;
            int i4 = z ? 45 : this.Y;
            c8711wQ.getClass();
            Image imageAcquireLatestImage = imageReader.acquireLatestImage();
            byte[] byteArray = null;
            if (imageAcquireLatestImage != null) {
                try {
                    Image.Plane plane = imageAcquireLatestImage.getPlanes()[0];
                    int rowStride = ((plane.getRowStride() - (plane.getPixelStride() * i2)) / plane.getPixelStride()) + i2;
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rowStride, i3, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.copyPixelsFromBuffer(plane.getBuffer());
                    Bitmap bitmapCreateBitmap2 = rowStride != i2 ? Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, i2, i3) : bitmapCreateBitmap;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmapCreateBitmap2.compress(Bitmap.CompressFormat.JPEG, i4, byteArrayOutputStream);
                    if (bitmapCreateBitmap2 != bitmapCreateBitmap) {
                        bitmapCreateBitmap.recycle();
                    }
                    bitmapCreateBitmap2.recycle();
                    byteArray = byteArrayOutputStream.toByteArray();
                } catch (Exception unused) {
                } catch (Throwable th) {
                    imageAcquireLatestImage.close();
                    throw th;
                }
                imageAcquireLatestImage.close();
            }
            if (byteArray != null) {
                C8711wQ c8711wQ2 = this.U;
                c8711wQ2.getClass();
                C8711wQ.m = byteArray;
                C8711wQ.n = System.currentTimeMillis();
                ((InterfaceC0139Bi0) c8711wQ2.c).k(byteArray);
            } else {
                try {
                    nu1 = ((InterfaceC0035Ai0) this.U.b).a();
                } catch (Throwable th2) {
                    nu1 = new NU1(th2);
                }
                OU1.a(nu1);
            }
            float f = z ? 0.5f : this.Z;
            this.T = wu;
            this.S = 1;
            if (R03.b((long) (1000.0f / f), this) == xu) {
                return xu;
            }
        }
        return UG2.a;
    }
}
