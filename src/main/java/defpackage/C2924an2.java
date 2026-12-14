package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.ByteArrayOutputStream;

/* JADX INFO: renamed from: an2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2924an2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ byte[] S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C3727dn2 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ C2296Wb2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2924an2(byte[] bArr, String str, C3727dn2 c3727dn2, String str2, C2296Wb2 c2296Wb2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = bArr;
        this.T = str;
        this.U = c3727dn2;
        this.V = str2;
        this.W = c2296Wb2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2924an2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2924an2(this.S, this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Bitmap bitmapDecodeByteArray;
        byte[] byteArray;
        Gg3.i(obj);
        byte[] bArr = this.S;
        String str = this.T;
        C3727dn2 c3727dn2 = this.U;
        if (bArr != null && AbstractC8011tn2.o(str)) {
            return C7191qj1.O(c3727dn2.a, "story_image", bArr, null);
        }
        if (bArr != null) {
            try {
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            } catch (Throwable unused) {
                bitmapDecodeByteArray = null;
            }
        } else {
            bitmapDecodeByteArray = null;
        }
        Bitmap bitmapA = GN1.a(GN1.a, c3727dn2.a, bitmapDecodeByteArray, this.T, null, this.V, bitmapDecodeByteArray != null ? FN1.DARK : FN1.GRADIENT, this.W, 0.17f, 8);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((bitmapA.getWidth() * bitmapA.getHeight()) / 4);
            try {
                bitmapA.compress(Bitmap.CompressFormat.JPEG, 92, byteArrayOutputStream);
                byteArray = byteArrayOutputStream.toByteArray();
                AbstractC8254uh3.a(byteArrayOutputStream, null);
                bitmapA.recycle();
                if (bitmapDecodeByteArray != null) {
                    bitmapDecodeByteArray.recycle();
                }
                if (byteArray != null) {
                    return C7191qj1.O(c3727dn2.a, "story_".concat(AbstractC5868ln2.p0(24, str)), byteArray, null);
                }
                return null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(byteArrayOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable unused2) {
            byteArray = null;
        }
    }
}
