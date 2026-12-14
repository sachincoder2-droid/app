package defpackage;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.os.Build;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: wy0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8857wy0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5646kz0 S;
    public final /* synthetic */ byte[] T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8857wy0(C5646kz0 c5646kz0, byte[] bArr, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5646kz0;
        this.T = bArr;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8857wy0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8857wy0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C2378Ww0 c2378Ww0;
        Gg3.i(obj);
        this.S.d.getClass();
        try {
            int i = Build.VERSION.SDK_INT;
            byte[] bArr = this.T;
            Bitmap bitmapDecodeBitmap = i >= 28 ? ImageDecoder.decodeBitmap(ImageDecoder.createSource(ByteBuffer.wrap(bArr)), new C1858Rw0()) : C2962ax0.c(bArr);
            if (bitmapDecodeBitmap == null) {
                return null;
            }
            try {
                byte[] bArrD = C2962ax0.d(bitmapDecodeBitmap);
                if (bArrD != null) {
                    bitmapDecodeBitmap.getWidth();
                    bitmapDecodeBitmap.getHeight();
                    c2378Ww0 = new C2378Ww0(bArrD);
                } else {
                    c2378Ww0 = null;
                }
                return c2378Ww0;
            } finally {
                bitmapDecodeBitmap.recycle();
            }
        } catch (Throwable unused) {
            return null;
        }
    }
}
