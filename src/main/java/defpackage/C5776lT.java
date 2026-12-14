package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;

/* JADX INFO: renamed from: lT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5776lT {
    public static final C5776lT a = new C5776lT();

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object a(Context context, String str, String str2, String str3, boolean z, InterfaceC4174fU interfaceC4174fU) {
        C4974iT c4974iT;
        C2296Wb2 c2296Wb2;
        byte[] byteArray;
        String str4 = str3;
        if (interfaceC4174fU instanceof C4974iT) {
            c4974iT = (C4974iT) interfaceC4174fU;
            int i = c4974iT.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4974iT.U = i - Integer.MIN_VALUE;
            } else {
                c4974iT = new C4974iT(interfaceC4174fU);
            }
        } else {
            c4974iT = new C4974iT(interfaceC4174fU);
        }
        Object objH = c4974iT.T;
        XU xu = XU.O;
        int i2 = c4974iT.U;
        if (i2 == 0) {
            Gg3.i(objH);
            c2296Wb2 = z ? C5910ly0.b : C5910ly0.a;
            Bitmap bitmapA = GN1.a(GN1.a, context, null, str, "", str2, FN1.GRADIENT, c2296Wb2, 0.0f, 128);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((bitmapA.getWidth() * bitmapA.getHeight()) / 4);
                try {
                    bitmapA.compress(Bitmap.CompressFormat.JPEG, 92, byteArrayOutputStream);
                    byteArray = byteArrayOutputStream.toByteArray();
                    AbstractC8254uh3.a(byteArrayOutputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(byteArrayOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable unused) {
                byteArray = null;
            }
            bitmapA.recycle();
            if (byteArray != null) {
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C5240jT c5240jT = new C5240jT(null, context, str4, byteArray);
                c4974iT.R = str4;
                c4974iT.S = c2296Wb2;
                c4974iT.U = 1;
                objH = AbstractC5030if3.h(executorC8203uX, c5240jT, c4974iT);
                if (objH == xu) {
                    return xu;
                }
            }
            return null;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C2296Wb2 c2296Wb3 = c4974iT.S;
        String str5 = c4974iT.R;
        Gg3.i(objH);
        c2296Wb2 = c2296Wb3;
        str4 = str5;
        String str6 = (String) objH;
        if (str6 != null) {
            C6446ny0.a.b(str6, str4, c2296Wb2);
            return str6;
        }
        return null;
    }
}
